package com.hotel.service;

import com.hotel.dto.HotelDto;
import com.hotel.entity.Hotel;
import com.hotel.exception.ResourceNotFoundException;
import com.hotel.repository.HotelRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class HotelService {
    
    private static final Logger logger = LoggerFactory.getLogger(HotelService.class);
    private final HotelRepository hotelRepository;
    
    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }
    
    @Transactional(readOnly = true)
    public List<HotelDto> getAllHotels() {
        logger.info("Отримання всіх готелів");
        return hotelRepository.findAll().stream().map(this::convertToDto).collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public HotelDto getHotelById(Long id) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Готель", "id", id));
        return convertToDto(hotel);
    }
    
    public HotelDto createHotel(HotelDto dto) {
        logger.info("Створення готелю: {}", dto.getName());
        Hotel hotel = new Hotel();
        hotel.setName(dto.getName());
        hotel.setAddress(dto.getAddress());
        hotel.setCity(dto.getCity());
        hotel.setStars(dto.getStars());
        hotel = hotelRepository.save(hotel);
        return convertToDto(hotel);
    }
    
    public HotelDto updateHotel(Long id, HotelDto dto) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Готель", "id", id));
        hotel.setName(dto.getName());
        hotel.setAddress(dto.getAddress());
        hotel.setCity(dto.getCity());
        hotel.setStars(dto.getStars());
        hotel = hotelRepository.save(hotel);
        return convertToDto(hotel);
    }
    
    public void deleteHotel(Long id) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Готель", "id", id));
        hotelRepository.delete(hotel);
    }
    
    @Transactional(readOnly = true)
    public List<HotelDto> findByCity(String city) {
        return hotelRepository.findByCity(city).stream().map(this::convertToDto).collect(Collectors.toList());
    }
    
    private HotelDto convertToDto(Hotel hotel) {
        HotelDto dto = new HotelDto();
        dto.setId(hotel.getId());
        dto.setName(hotel.getName());
        dto.setAddress(hotel.getAddress());
        dto.setCity(hotel.getCity());
        dto.setStars(hotel.getStars());
        dto.setRoomCount(hotel.getRooms() != null ? hotel.getRooms().size() : 0);
        return dto;
    }
}

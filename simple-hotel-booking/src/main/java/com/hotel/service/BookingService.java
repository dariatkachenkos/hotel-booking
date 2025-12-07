package com.hotel.service;

import com.hotel.dto.BookingDto;
import com.hotel.entity.Booking;
import com.hotel.entity.Room;
import com.hotel.exception.BadRequestException;
import com.hotel.exception.ResourceNotFoundException;
import com.hotel.repository.BookingRepository;
import com.hotel.repository.RoomRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class BookingService {
    
    private static final Logger logger = LoggerFactory.getLogger(BookingService.class);
    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    
    public BookingService(BookingRepository bookingRepository, RoomRepository roomRepository) {
        this.bookingRepository = bookingRepository;
        this.roomRepository = roomRepository;
    }
    
    public BookingDto createBooking(BookingDto dto) {
        logger.info("Створення бронювання для: {}", dto.getGuestName());
        
        // Знаходимо номер
        Room room = roomRepository.findById(dto.getRoomId())
                .orElseThrow(() -> new ResourceNotFoundException("Номер", "id", dto.getRoomId()));
        
        // Перевіряємо доступність
        if (!room.getAvailable()) {
            throw new BadRequestException("Номер недоступний для бронювання");
        }
        
        // Перевіряємо дати
        if (dto.getCheckOutDate().isBefore(dto.getCheckInDate()) ||
            dto.getCheckOutDate().isEqual(dto.getCheckInDate())) {
            throw new BadRequestException("Дата виїзду має бути пізніше дати заїзду");
        }
        
        // Перевіряємо конфлікти
        List<Booking> conflicts = bookingRepository.findConflictingBookings(
                room.getId(), dto.getCheckInDate(), dto.getCheckOutDate());
        if (!conflicts.isEmpty()) {
            throw new BadRequestException("Номер вже заброньований на вказані дати");
        }
        
        // Створюємо бронювання
        Booking booking = new Booking();
        booking.setRoom(room);
        booking.setGuestName(dto.getGuestName());
        booking.setGuestEmail(dto.getGuestEmail());
        booking.setGuestPhone(dto.getGuestPhone());
        booking.setCheckInDate(dto.getCheckInDate());
        booking.setCheckOutDate(dto.getCheckOutDate());
        booking.setStatus(Booking.BookingStatus.CONFIRMED);
        
        // Розраховуємо вартість
        long nights = booking.getNights();
        BigDecimal totalPrice = room.getPricePerNight().multiply(BigDecimal.valueOf(nights));
        booking.setTotalPrice(totalPrice);
        
        booking = bookingRepository.save(booking);
        logger.info("Бронювання створено ID: {}, вартість: {}", booking.getId(), totalPrice);
        
        return convertToDto(booking);
    }
    
    @Transactional(readOnly = true)
    public BookingDto getBookingById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Бронювання", "id", id));
        return convertToDto(booking);
    }
    
    @Transactional(readOnly = true)
    public List<BookingDto> getAllBookings() {
        return bookingRepository.findAll().stream().map(this::convertToDto).collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<BookingDto> getBookingsByHotel(Long hotelId) {
        logger.info("Отримання бронювань готелю ID: {}", hotelId);
        return bookingRepository.findByHotelId(hotelId).stream().map(this::convertToDto).collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<BookingDto> getBookingsByRoom(Long roomId) {
        return bookingRepository.findByRoomId(roomId).stream().map(this::convertToDto).collect(Collectors.toList());
    }
    
    public BookingDto cancelBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Бронювання", "id", id));
        
        if (booking.getStatus() == Booking.BookingStatus.CANCELLED) {
            throw new BadRequestException("Бронювання вже скасовано");
        }
        
        booking.setStatus(Booking.BookingStatus.CANCELLED);
        booking = bookingRepository.save(booking);
        logger.info("Бронювання ID: {} скасовано", id);
        
        return convertToDto(booking);
    }
    
    public void deleteBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Бронювання", "id", id));
        bookingRepository.delete(booking);
    }
    
    private BookingDto convertToDto(Booking booking) {
        BookingDto dto = new BookingDto();
        dto.setId(booking.getId());
        dto.setRoomId(booking.getRoom().getId());
        dto.setGuestName(booking.getGuestName());
        dto.setGuestEmail(booking.getGuestEmail());
        dto.setGuestPhone(booking.getGuestPhone());
        dto.setCheckInDate(booking.getCheckInDate());
        dto.setCheckOutDate(booking.getCheckOutDate());
        dto.setTotalPrice(booking.getTotalPrice());
        dto.setStatus(booking.getStatus());
        dto.setRoomNumber(booking.getRoom().getRoomNumber());
        dto.setHotelName(booking.getRoom().getHotel().getName());
        dto.setNights(booking.getNights());
        return dto;
    }
}

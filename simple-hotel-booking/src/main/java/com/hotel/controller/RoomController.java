package com.hotel.controller;

import com.hotel.dto.RoomDto;
import com.hotel.service.RoomService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**REST контролер для номерів.*/
@RestController
@RequestMapping("/api/rooms")
public class RoomController {
    
    private final RoomService roomService;
    
    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }
    
    // GET /api/rooms/hotel/{hotelId} - отримати номери готелю
    @GetMapping("/hotel/{hotelId}")
    public ResponseEntity<List<RoomDto>> getRoomsByHotel(@PathVariable Long hotelId) {
        return ResponseEntity.ok(roomService.getRoomsByHotel(hotelId));
    }
    
    // GET /api/rooms/hotel/{hotelId}/available - доступні номери
    @GetMapping("/hotel/{hotelId}/available")
    public ResponseEntity<List<RoomDto>> getAvailableRooms(@PathVariable Long hotelId) {
        return ResponseEntity.ok(roomService.getAvailableRooms(hotelId));
    }
    
    // GET /api/rooms/{id} - номер за ID
    @GetMapping("/{id}")
    public ResponseEntity<RoomDto> getRoomById(@PathVariable Long id) {
        return ResponseEntity.ok(roomService.getRoomById(id));
    }
    
    // POST /api/rooms/hotel/{hotelId} - додати номер у готель
    @PostMapping("/hotel/{hotelId}")
    public ResponseEntity<RoomDto> createRoom(@PathVariable Long hotelId, @Valid @RequestBody RoomDto dto) {
        return new ResponseEntity<>(roomService.createRoom(hotelId, dto), HttpStatus.CREATED);
    }
    
    // PUT /api/rooms/{id} - оновити номер
    @PutMapping("/{id}")
    public ResponseEntity<RoomDto> updateRoom(@PathVariable Long id, @Valid @RequestBody RoomDto dto) {
        return ResponseEntity.ok(roomService.updateRoom(id, dto));
    }
    
    // DELETE /api/rooms/{id} - видалити номер
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRoom(@PathVariable Long id) {
        roomService.deleteRoom(id);
        return ResponseEntity.noContent().build();
    }
}

package com.hotel.repository;

import com.hotel.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

/** Репозиторій для роботи з бронюваннями.*/
@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    
    /**Знайти бронювання за ID номера.*/
    List<Booking> findByRoomId(Long roomId);
    
    /** Знайти всі бронювання готелю.*/
    @Query("SELECT b FROM Booking b WHERE b.room.hotel.id = :hotelId")
    List<Booking> findByHotelId(@Param("hotelId") Long hotelId);
    
    /**Знайти бронювання за email гостя.*/
    List<Booking> findByGuestEmail(String email);
    
    /**Перевірити конфліктуючі бронювання.*/
    @Query("SELECT b FROM Booking b WHERE b.room.id = :roomId " +
           "AND b.status != 'CANCELLED' " +
           "AND ((b.checkInDate <= :checkOut AND b.checkOutDate >= :checkIn))")
    List<Booking> findConflictingBookings(
            @Param("roomId") Long roomId,
            @Param("checkIn") LocalDate checkIn,
            @Param("checkOut") LocalDate checkOut
    );
}

package com.hotel.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/** Сутність Бронювання.*/
@Entity
@Table(name = "bookings")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Booking {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    /**Ім'я гостя.*/
    @Column(nullable = false)
    private String guestName;
    
    /**Email гостя.*/
    @Column(nullable = false)
    private String guestEmail;
    
    /** Телефон гостя. */
    @Column(nullable = false)
    private String guestPhone;
    
    /**Дата заїзду. */
    @Column(nullable = false)
    private LocalDate checkInDate;
    
    /** Дата виїзду.*/
    @Column(nullable = false)
    private LocalDate checkOutDate;
    
    /** Загальна вартість.*/
    @Column(nullable = false)
    private BigDecimal totalPrice;
    
    /**Статус бронювання.*/
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status = BookingStatus.CONFIRMED;
    
    /**
     * Номер, який заброньовано.
     * @ManyToOne - багато бронювань на один номер*/
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;
    
    /** Кількість ночей.*/
    public long getNights() {
        return ChronoUnit.DAYS.between(checkInDate, checkOutDate);
    }
    
    /** Статуси бронювання.*/
    public enum BookingStatus {
        CONFIRMED,
        CANCELLED,
        COMPLETED
    }
}

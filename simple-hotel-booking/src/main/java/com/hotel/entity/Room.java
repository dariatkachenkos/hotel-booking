package com.hotel.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Сутність Номер готелю.*/
@Entity
@Table(name = "rooms")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Room {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    /**Номер кімнати.*/
    @Column(nullable = false)
    private String roomNumber;
    
    /**
     * Тип номера.
     * @Enumerated - зберігати як рядок
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RoomType type;
    
    /**
     * Ціна за ніч.
     * BigDecimal - для точних грошових розрахунків
     */
    @Column(nullable = false)
    private BigDecimal pricePerNight;
    
    /**
     * Максимальна кількість гостей.
     */
    @Column(nullable = false)
    private Integer capacity;
    
    /**
     * Чи доступний номер.
     */
    @Column(nullable = false)
    private Boolean available = true;
    
    /**
     * Готель, до якого належить номер.
     * @JoinColumn - створює колонку hotel_id
     * fetch = LAZY - завантажувати готель тільки при зверненні
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hotel_id", nullable = false)
    private Hotel hotel;
    
    /** Список бронювань цього номера. */
    @OneToMany(mappedBy = "room", cascade = CascadeType.ALL)
    private List<Booking> bookings = new ArrayList<>();
    
    /** Типи номерів.*/
    public enum RoomType {
        STANDARD,
        DELUXE,
        SUITE
    }
}

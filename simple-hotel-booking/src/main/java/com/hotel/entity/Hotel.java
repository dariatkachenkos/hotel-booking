package com.hotel.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.ArrayList;
import java.util.List;

/** Сутність Готель.*/
@Entity
@Table(name = "hotels")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Hotel {
    
    /**
     * Унікальний ідентифікатор.
     * @Id - первинний ключ
     * @GeneratedValue - автоматична генерація
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    /** Назва готелю.*/
    @Column(nullable = false)
    private String name;
    
    /** Адреса готелю.*/
    @Column(nullable = false)
    private String address;
    
    /** Місто.*/
    @Column(nullable = false)
    private String city;
    
    /** Кількість зірок (рейтинг).*/
    @Column(nullable = false)
    private Integer stars;
    
    /** Список номерів готелю.
     * 
     * @OneToMany - один готель має багато номерів
     * mappedBy - зв'язок керується полем "hotel" у класі Room
     * cascade = ALL - операції каскадуються на номери
     * orphanRemoval - видалені номери видаляються з БД
     */
    @OneToMany(mappedBy = "hotel", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Room> rooms = new ArrayList<>();
    
    /**Допоміжний метод для додавання номера.*/
    public void addRoom(Room room) {
        rooms.add(room);
        room.setHotel(this);
    }
    
    /**Допоміжний метод для видалення номера.*/
    public void removeRoom(Room room) {
        rooms.remove(room);
        room.setHotel(null);
    }
}

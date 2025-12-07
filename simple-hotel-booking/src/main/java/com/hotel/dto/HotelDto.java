package com.hotel.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO для готелю.
 *Data Transfer Object- об'єкт для передачі даних. Використовується для відокремлення API від Entity.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HotelDto {
    
    private Long id;
    
    @NotBlank(message = "Назва готелю обов'язкова")
    private String name;
    
    @NotBlank(message = "Адреса обов'язкова")
    private String address;
    
    @NotBlank(message = "Місто обов'язкове")
    private String city;
    
    @NotNull(message = "Кількість зірок обов'язкова")
    @Min(value = 1, message = "Мінімум 1 зірка")
    @Max(value = 5, message = "Максимум 5 зірок")
    private Integer stars;
    
    private Integer roomCount;
}

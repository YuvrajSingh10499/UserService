package com.user.service.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class HotelDto {

    private String hotelid;
    private String name;
    private String location;
    private LocalDateTime createdAt;
    private LocalDateTime lastUpdateAt;
}

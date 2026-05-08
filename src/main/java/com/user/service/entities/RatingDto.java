package com.user.service.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RatingDto {
    private String ratingId;
    private String hotelId;
    private String userId;
    private int rating;
    private String feedback;
	private LocalDateTime createdAt;
	private LocalDateTime lastUpdateAt;
    private HotelDto hotel;
}

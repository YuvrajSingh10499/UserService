package com.user.service.Controller;

import com.user.service.entities.HotelDto;
import com.user.service.entities.RatingDto;
import com.user.service.entities.User;
import com.user.service.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    UserService userService ;

    @Autowired
    RestTemplate restTemplate;

    @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody User user){
        User user1 = userService.saveUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(user1);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<User> getUser(@PathVariable String userId){
        User user = userService.getUser(userId);
        RatingDto[] ratings = restTemplate.getForObject("http://RATING-SERVICE/ratings/user/"+user.getUserId(), RatingDto[].class);

        List<RatingDto> ratingDtoList = Arrays.stream(ratings).toList().stream().map(rating ->{
                HotelDto hotel = restTemplate.getForObject("http://HOTEL-SERVICE/hotels/"+rating.getHotelId(),HotelDto.class);
                rating.setHotel(hotel);
                return rating;
        }).collect(Collectors.toList());

        user.setRatings(ratingDtoList);
        return ResponseEntity.ok(user);
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers(){
        List<User> userList = userService.getAllUsers();
            userList = userList.stream().map(user -> {
                RatingDto[] ratings = restTemplate.getForObject("http://RATING-SERVICE/ratings/user/"+user.getUserId(), RatingDto[].class);
                List<RatingDto> ratingDtoList = Arrays.stream(ratings).toList().stream().map(rating ->{
                    HotelDto hotel = restTemplate.getForObject("http://HOTEL-SERVICE/hotels/"+rating.getHotelId(),HotelDto.class);
                    rating.setHotel(hotel);
                    return rating;
                }).collect(Collectors.toList());

                user.setRatings(ratingDtoList);
                return user;
            }).collect(Collectors.toList());
        return ResponseEntity.ok(userList);
    }
}

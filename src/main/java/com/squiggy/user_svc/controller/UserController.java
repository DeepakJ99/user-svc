package com.squiggy.user_svc.controller;


import com.squiggy.api_spec.DTO.RestaurantDTO;
import com.squiggy.api_spec.DTO.RestaurantExpandedDTO;
import com.squiggy.api_spec.DTO.PlacedOrderDTO;
import com.squiggy.user_svc.model.DAO.User;
import com.squiggy.user_svc.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("v1/users")
public class UserController {

    @Autowired
    UserService userService;
    private static final User user = new User();
    UserController() {
        user.setName("Alice");
        user.setPassword("password");
    }
    @GetMapping("/")
    public ResponseEntity<List<RestaurantDTO>> getAllRestaurants(@RequestParam Double x, @RequestParam Double y) {
        try{
            List<RestaurantDTO> restaurantDTOS = userService.getAllNearbyRestaurants(x,y);
            return new ResponseEntity<>(restaurantDTOS, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getOne/{id}")
    public ResponseEntity<RestaurantExpandedDTO> getRestaurantMenu(@PathVariable UUID id) {
        try{
            RestaurantExpandedDTO restaurantMenuDTO = userService.getRestaurant(id);
            return new ResponseEntity<>(restaurantMenuDTO, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/place")
    public ResponseEntity<Boolean> placeOrder(@RequestBody PlacedOrderDTO placedOrderDTO) {
        try{
            boolean b = userService.placeOrder(UUID.randomUUID().toString(), placedOrderDTO.getRestaurantId(), placedOrderDTO.getMenuItemIds());
            return new ResponseEntity<>(b, HttpStatus.OK);
        }
        catch (Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}

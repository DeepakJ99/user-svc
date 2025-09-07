package com.squiggy.user_svc.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.squiggy.api_spec.DTO.OrderedMenuItemDTO;
import com.squiggy.api_spec.DTO.PlacedOrderDTO;
import com.squiggy.api_spec.DTO.RestaurantDTO;
import com.squiggy.api_spec.DTO.RestaurantExpandedDTO;
import com.squiggy.user_svc.client.RestaurantClient;
import com.squiggy.user_svc.service.event.EventPubSub;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class UserService {
    private final RestaurantClient restaurantClient;
    private final EventPubSub eventPubSub;
    private static final UUID user = UUID.randomUUID();
    public UserService(RestaurantClient restaurantClient, EventPubSub eventPubSub) {
        this.restaurantClient = restaurantClient;
        this.eventPubSub = eventPubSub;
    }

    public List<RestaurantDTO> getAllNearbyRestaurants(Double x, Double y) {
        try {
            return restaurantClient.fetchAllRestaurantsAroundMe(x,y);
        }catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public RestaurantExpandedDTO getRestaurant(UUID id) {
        try{
            return restaurantClient.fetchMenuForRestaurant(id);
        }catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean placeOrder (String userId, String restaurantId, Map<String, Integer> menuItems) throws JsonProcessingException {
        eventPubSub.produce(userId, UUID.randomUUID().toString(), restaurantId, menuItems);
        return false;
    }
}

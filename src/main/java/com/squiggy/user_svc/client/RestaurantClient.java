package com.squiggy.user_svc.client;

import com.squiggy.api_spec.DTO.RestaurantDTO;
import com.squiggy.api_spec.DTO.RestaurantExpandedDTO;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.UUID;

@Component
public class RestaurantClient {
    private static String BASE_URL = "http://localhost:8081/v1/restaurants";
    private static RestTemplate restTemplate = new RestTemplate();
    public List fetchAllRestaurantsAroundMe(Double x, Double y){
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(BASE_URL+"/getAll")
                .queryParam("x",x)
                .queryParam("y",y);
        ResponseEntity<List> restaurants = restTemplate.exchange(builder.toUriString(), HttpMethod.GET, null, List.class);

        return restaurants.getBody();
    }

    public RestaurantExpandedDTO fetchMenuForRestaurant(UUID id) {
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(BASE_URL+"/get/"+id.toString());
        try{
            ResponseEntity<RestaurantExpandedDTO> responseEntity = restTemplate.exchange(builder.toUriString(), HttpMethod.GET, null, RestaurantExpandedDTO.class);
            return responseEntity.getBody();
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
}

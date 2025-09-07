package com.squiggy.user_svc.service.event;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.squiggy.api_spec.DTO.OrderedMenuItemDTO;
import com.squiggy.api_spec.DTO.event.DeliveryPartnerEvent;
import com.squiggy.api_spec.DTO.event.OrderInitiationEvent;
import com.squiggy.api_spec.DTO.event.OrderStatusUpdateEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;


@Service
public class EventPubSub {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();
    public EventPubSub(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @KafkaListener(topics = "orders-channel", groupId = "user-svc")
    public void consume(String jsonString) throws JsonProcessingException {
        System.out.println(jsonString);
        try{
            OrderStatusUpdateEvent orderStatusUpdateEvent = objectMapper.readValue(jsonString, OrderStatusUpdateEvent.class);
            switch (orderStatusUpdateEvent.getOrderStatus()){
                case CONFIRMED -> {
                    System.out.println("Order Confirmed");
                }
                case CANCELLED -> {
                    System.out.println("Order Cancelled");
                }
                case IN_PROGRESS -> {
                    System.out.println("Order In Progress");
                }
                case READY_FOR_PICKUP -> {
                    System.out.println("Ready for pickup");
                }
                case PICKED_UP -> {
                    System.out.println("Picked up");
                }
                case COMPLETED -> {
                    System.out.println("Order Completed");
                }
            }
        }catch (JsonProcessingException e){

        }

    }
    @KafkaListener(topics = "riders-channel", groupId = "user-svc")
    public void consumeRiders(String jsonString) throws JsonProcessingException {
        System.out.println(jsonString);
        try{
            DeliveryPartnerEvent deliveryPartnerEvent = objectMapper.readValue(jsonString, DeliveryPartnerEvent.class);
            switch (deliveryPartnerEvent.getStatus()){
                case ASSIGNED-> {
                    System.out.println("Delivery Partner Assigned");
                }
                case ARRIVED_AT_RESTAURANT -> {
                    System.out.println("Partner arrived at the restaurant");
                }
                case ARRIVED_AT_LOCATION -> {
                    System.out.println("Partner arrived at the location");
                }
            }
        }catch (JsonProcessingException e){

        }

    }
    public void produce(String userId, String orderId, String restaurantId, Map<String, Integer> itemsOrderedDTO) throws JsonProcessingException {
        OrderInitiationEvent orderInitiationEvent = new OrderInitiationEvent(userId, orderId, restaurantId, itemsOrderedDTO);
        kafkaTemplate.send("orders-channel", objectMapper.writeValueAsString(orderInitiationEvent));
    }
}

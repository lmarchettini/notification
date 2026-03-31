package it.aruba.notification.entity;


import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Builder;
import lombok.Data;

@Document(collection = "delivery_events")
@Data
@Builder
public class DeliveryEvent {

    @Id
    private String id;

    private Integer requestId;
    private String oldStatus;
    private String newStatus;
    private LocalDateTime timestamp;
    private String eventKey;
}
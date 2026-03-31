package it.aruba.notification.dto;


import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DeliveryEventResponse {

    private Integer requestId;
    private String oldStatus;
    private String newStatus;
    private LocalDateTime timestamp;
}
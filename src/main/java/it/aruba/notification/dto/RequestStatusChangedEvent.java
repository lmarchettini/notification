package it.aruba.notification.dto;


import java.time.LocalDateTime;

import lombok.Data;

@Data
public class RequestStatusChangedEvent {

    private Integer requestId;
    private String oldStatus;
    private String newStatus;
    private LocalDateTime timestamp;
}
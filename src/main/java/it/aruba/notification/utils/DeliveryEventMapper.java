package it.aruba.notification.utils;



import it.aruba.notification.dto.DeliveryEventResponse;
import it.aruba.notification.entity.DeliveryEvent;

public class DeliveryEventMapper {

    public static DeliveryEventResponse toResponse(DeliveryEvent entity) {
        return DeliveryEventResponse.builder()
                .requestId(entity.getRequestId())
                .oldStatus(entity.getOldStatus())
                .newStatus(entity.getNewStatus())
                .timestamp(entity.getTimestamp())
                .build();
    }
}
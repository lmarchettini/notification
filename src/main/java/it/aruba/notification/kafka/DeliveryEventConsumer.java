package it.aruba.notification.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

import it.aruba.notification.dto.RequestStatusChangedEvent;
import it.aruba.notification.service.DeliveryEventService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@AllArgsConstructor
public class DeliveryEventConsumer {

	private final DeliveryEventService service;

	@KafkaListener(topics = "${kafka.topic.main}", groupId = "${kafka.group-id}")
	public void consume(RequestStatusChangedEvent event, Acknowledgment ack) {

		log.info("Received event for request {}: {} -> {}", event.getRequestId(), event.getOldStatus(),
				event.getNewStatus());
		try {

			service.saveEvent(event);
			// diamo l'ack al broker solo se il salvataggio è andato a buon fine
			ack.acknowledge();
		} catch (Exception ex) {

			log.error("Error processing event {}", event.getRequestId(), ex);
			// trigger per retry kafka
			throw ex;
		}
	}
}
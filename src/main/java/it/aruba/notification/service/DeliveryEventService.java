package it.aruba.notification.service;

import java.util.List;

import org.springframework.stereotype.Service;

import it.aruba.notification.dto.RequestStatusChangedEvent;
import it.aruba.notification.entity.DeliveryEvent;
import it.aruba.notification.repository.DeliveryEventRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class DeliveryEventService {

	private final DeliveryEventRepository repository;

	public void saveEvent(RequestStatusChangedEvent event) {

		// facciamo una verifica prima di salvare per scartare eventuali messaggi
		// doppi(IDEMPOTENZA)
		String eventKey = event.getRequestId() + "_" + event.getNewStatus();
		if (repository.findByEventKey(eventKey).isPresent()) {
			log.warn("Duplicate event skipped: {}", eventKey);
			return;
		}

		DeliveryEvent entity = DeliveryEvent.builder().requestId(event.getRequestId()).oldStatus(event.getOldStatus())
				.newStatus(event.getNewStatus()).eventKey(eventKey).timestamp(event.getTimestamp()).build();

		log.info("Saving event: {}", entity);
		repository.save(entity);
	}

	public List<DeliveryEvent> getAllEvents() {
		return repository.findAllByOrderByTimestampDesc();
	}

	public List<DeliveryEvent> getEventsByRequestId(Integer requestId) {
		List<DeliveryEvent> events = repository.findByRequestId(requestId);
		if (events.isEmpty()) {
			throw new IllegalArgumentException("No events found for requestId " + requestId);
		}
		return events;
	}
}
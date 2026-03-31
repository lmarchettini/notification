package it.aruba.notification.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import it.aruba.notification.dto.DeliveryEventResponse;
import it.aruba.notification.entity.DeliveryEvent;
import it.aruba.notification.service.DeliveryEventService;
import it.aruba.notification.utils.DeliveryEventMapper;
import jakarta.validation.constraints.Min;

@Validated
@RestController
@RequestMapping("/notifications")
public class DeliveryEventController {

	private final DeliveryEventService service;

	public DeliveryEventController(DeliveryEventService service) {
		this.service = service;
	}

	@GetMapping
	public ResponseEntity<List<DeliveryEventResponse>> getAll() {
		List<DeliveryEventResponse> response = service.getAllEvents().stream().map(DeliveryEventMapper::toResponse)
				.toList();

		return ResponseEntity.ok(response);
	}

	@GetMapping("/{requestId}")
	public ResponseEntity<List<DeliveryEventResponse>> getByRequestId(@PathVariable Integer requestId) {

		List<DeliveryEventResponse> response = service.getEventsByRequestId(requestId)
				.stream()
				.map(DeliveryEventMapper::toResponse)
				.toList();

		return ResponseEntity.ok(response);
	}

}
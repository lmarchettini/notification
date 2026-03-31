package it.aruba.notification.repository;


import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import it.aruba.notification.entity.DeliveryEvent;

public interface DeliveryEventRepository extends MongoRepository<DeliveryEvent, String> {
	Optional<DeliveryEvent> findByEventKey(String eventKey);
	List<DeliveryEvent> findByRequestId(Integer requestId);
    List<DeliveryEvent> findAllByOrderByTimestampDesc();
}
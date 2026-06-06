package in.ashokit.cs.service;

import in.ashokit.EmployeeCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeEventProducer {

    private final KafkaTemplate<String, EmployeeCreatedEvent>  kt;

    public void publish(EmployeeCreatedEvent event) {
        kt.send("employee-events", event);
    }
}

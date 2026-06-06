package in.ashokit.cs.service;

import in.ashokit.EmployeeCreatedEvent;
import in.ashokit.cs.dto.CreateEmployeeRequest;
import in.ashokit.cs.model.Employee;
import in.ashokit.cs.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
    @Autowired
    EmployeeRepository repository;

    @Autowired
    EmployeeEventProducer producer;

    public Long createEmployee(CreateEmployeeRequest request) {
        Employee employee = new Employee();

        employee.setName(request.getName());
        employee.setSalary(request.getSalary());
        employee.setDepartment(request.getDepartment());
        Employee saved = repository.save(employee);

        EmployeeCreatedEvent event = new EmployeeCreatedEvent(saved.getId(), saved.getName(), saved.getSalary(), saved.getDepartment());
        producer.publish(event);
        System.out.println("event sent to kafka");
        return saved.getId();
    }

}

package in.ashokit.cs.controller;

import in.ashokit.cs.dto.CreateEmployeeRequest;
import in.ashokit.cs.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {
    @Autowired
    EmployeeService service;

    @PostMapping(value="/api/save")
    public Long createEmployee(@RequestBody CreateEmployeeRequest request) {
        return service.createEmployee(request);
    }

}

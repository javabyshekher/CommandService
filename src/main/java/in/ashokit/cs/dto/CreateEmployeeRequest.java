package in.ashokit.cs.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class CreateEmployeeRequest {
    private String name;
    private Double salary;
    private String department;

}

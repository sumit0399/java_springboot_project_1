package springtutorial.springtutoprojrct.controllars;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import springtutorial.springtutoprojrct.dataTransferObject.EmployeeDTO;
import springtutorial.springtutoprojrct.services.EmployeeService;

import java.time.LocalDate;

@RestController
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping(path = "/employees/{id}")
    public EmployeeDTO getEmployeeById(@PathVariable ("id") long employeeId)
    {
        return new employeeService.getEmployeeById(employeeId);
    }

    @PostMapping(path = "/employees")
    public EmployeeDTO createNewEmployee(@RequestBody EmployeeDTO employeeDTO)
    {
        return employeeService.createNewEmployee(employeeDTO);
    }

}

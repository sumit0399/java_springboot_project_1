package springtutorial.springtutoprojrct.dataTransferObject;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

public class EmployeeDTO {

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    private long id;
    private String name;
    private LocalDate dateOfJoining;
    private boolean isActive;


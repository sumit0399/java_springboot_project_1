package springtutorial.springtutoprojrct.entity;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.autoconfigure.domain.EntityScan;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class EmployeeEntity {



    private long id;
    private String name;
    private LocalDate dateOfJoining;
    private boolean isActive;


}

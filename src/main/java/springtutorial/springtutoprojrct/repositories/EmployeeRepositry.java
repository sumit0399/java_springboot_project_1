package springtutorial.springtutoprojrct.repositories;

import org.springframework.boot.autoconfigure.data.jpa.JpaRepositoriesAutoConfiguration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import springtutorial.springtutoprojrct.entity.EmployeeEntity;

@Repository
public interface EmployeeRepositry extends JpaRepository<EmployeeEntity, long > {
}

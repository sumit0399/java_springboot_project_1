package springtutorial.springtutoprojrct.services;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import springtutorial.springtutoprojrct.dataTransferObject.EmployeeDTO;
import springtutorial.springtutoprojrct.entity.EmployeeEntity;
import springtutorial.springtutoprojrct.repositories.EmployeeRepositry;

@Service
public class EmployeeService {


    final EmployeeRepositry employeeRepositry;

    final ModelMapper modelMapper;


    public EmployeeService(EmployeeRepositry employeeRepositry) {
        this.employeeRepositry = employeeRepositry;
    }

    public EmployeeService(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public EmployeeDTO getEmployeeById(Long id){
         EmployeeEntity employeeEntity =  employeeRepositry.getById(id);
         return modelMapper.map(employeeEntity, EmployeeDTO.class);


    }
    public EmployeeDTO createNewEmployee(EmployeeDTO employeeDTO)
    {
        EmployeeEntity employeeEntity = modelMapper.map(employeeDTO, EmployeeEntity.class);
        return modelMapper.map(employeeRepositry.save(employeeEntity), employeeDTO.class);
    }


}

package com.example.employee.Service;

import com.example.employee.EmployeeDTO.EmployeeDTO;
import com.example.employee.Model.Employee;
import com.example.employee.Repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    @Autowired
     private EmployeeRepo repo;

    public Employee Add (Employee employee){

        return repo.save(employee);
    }

    public List<EmployeeDTO> getByDept(String dept){
        return repo.getByDept(dept).stream().map(employee -> new EmployeeDTO(employee.getId(), employee.getName(), employee.getAge(), employee.getDept())).toList();
    }

    public List<EmployeeDTO>getByAge(int age){
        return repo.getByAge(age).stream().map(employee -> new EmployeeDTO(employee.getId(), employee.getName(), employee.getAge(), employee.getDept())).toList();
    }

    public List<EmployeeDTO>getBySalary(Long salary){
        return repo.getBYSalary(salary).stream().map(employee -> new EmployeeDTO(employee.getId(), employee.getName(), employee.getAge(), employee.getDept())).toList();
    }


    public List<EmployeeDTO> getAll(){
        return repo.findAll()
                .stream()
                .map(employee -> new EmployeeDTO(employee.getId(), employee.getName(), employee.getAge(), employee.getDept())).toList();

    }

    public EmployeeDTO getById(Long id){
        Employee employee=repo.findById(id).orElse(null);
        return new EmployeeDTO(employee.getId(),employee.getName(), employee.getAge(), employee.getDept());
    }

    public Employee update(Long id, EmployeeDTO employeeDTO){
        Employee get= repo.findById(id).orElse(null);
        if(get !=null){
            get.setName(employeeDTO.getName());
            get.setAge(employeeDTO.getAge());
            get.setDept(employeeDTO.getDept());
            return repo.save(get);
        }
        return  null;

    }

    public void Delete(Long id){
        repo.deleteById(id);
    }


}

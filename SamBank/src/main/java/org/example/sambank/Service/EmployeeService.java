package org.example.sambank.Service;

import lombok.RequiredArgsConstructor;
import org.example.sambank.Api.ApiException;
import org.example.sambank.DTO.EmployeeDTO;
import org.example.sambank.Model.Employee;
import org.example.sambank.Model.User;
import org.example.sambank.Repository.EmployeeRepository;
import org.example.sambank.Repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;

    //EMPLOYEE
    public Employee employeeInfo(Integer employee_id){
        Employee employee = employeeRepository.findEmployeeById(employee_id);
        if (employee == null){
            throw new ApiException("employee not found");
        }
        return employee;
    }

    //EMPLOYEE
    public void updateEmployee(Integer employee_id, Integer user_id, EmployeeDTO employeeDTO){
        User user = userRepository.findUserById(user_id);
        if (user == null){
            throw new ApiException("user not found");
        }
        Employee employee = employeeRepository.findEmployeeById(employee_id);
        if (employee == null){
            throw new ApiException("employee not found");
        }
        if (!employee.getUser().equals(user)){
            throw new ApiException("you are not have authority to do change");
        }
        BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
        user.setName(employeeDTO.getName());
        user.setEmail(employeeDTO.getEmail());
        user.setUsername(employeeDTO.getUsername());
        user.setPassword(bCryptPasswordEncoder.encode(employeeDTO.getPassword()));
        employee.setPosition(employeeDTO.getPosition());
        employee.setSalary(employeeDTO.getSalary());
        employee.setUser(user);
        employeeRepository.save(employee);

    }

    //EMPLOYEE
    public void deleteEmployee(Integer employee_id, Integer user_id){
        User user = userRepository.findUserById(user_id);
        if (user == null){
            throw new ApiException("user not found");
        }
        Employee employee = employeeRepository.findEmployeeById(employee_id);
        if (employee == null){
            throw new ApiException("employee not found");
        }
        if (!employee.getUser().equals(user)){
            throw new ApiException("you are not have authority to do change");
        }
        userRepository.delete(user);
    }

}

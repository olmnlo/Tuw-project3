package org.example.sambank.Service;

import lombok.RequiredArgsConstructor;
import org.example.sambank.Api.ApiException;
import org.example.sambank.DTO.CustomerDTO;
import org.example.sambank.DTO.EmployeeDTO;
import org.example.sambank.Model.Account;
import org.example.sambank.Model.Customer;
import org.example.sambank.Model.Employee;
import org.example.sambank.Model.User;
import org.example.sambank.Repository.AccountRepository;
import org.example.sambank.Repository.EmployeeRepository;
import org.example.sambank.Repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class AuthService {

    private final EmployeeRepository employeeRepository;
    private final AccountRepository accountRepository;
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();

    //ADMIN
    public List<User> getUsers(Integer user_id){
        User user = userRepository.findUserById(user_id);
        if (user == null){
            throw new ApiException("user not found");
        }
        return userRepository.findAll();
    }

    public List<Account> getAccounts(Integer user_id){
        User user = userRepository.findUserById(user_id);
        if (user == null){
            throw new ApiException("user not found");
        }
        return accountRepository.findAll();
    }

    //ALL
    public void registerEmployee(EmployeeDTO employeeDTO){
        //create user
        User user = new User();
        user.setUsername(employeeDTO.getUsername());
        user.setPassword(bCryptPasswordEncoder.encode(employeeDTO.getPassword()));
        user.setName(employeeDTO.getName());
        user.setEmail(employeeDTO.getEmail());
        user.setRole("EMPLOYEE");

        //create employee
        Employee employee = new Employee();
        employee.setPosition(employeeDTO.getPosition());
        employee.setSalary(employeeDTO.getSalary());
        //set employee -> user
        employee.setUser(user);
        //set user -> employee
        user.setEmployee(employee);
        //save user
        userRepository.save(user);
    }

    //ALL
    public void registerCustomer(CustomerDTO customerDTO){
        //crate user
        User user = new User();
        user.setUsername(customerDTO.getUsername());
        user.setPassword(bCryptPasswordEncoder.encode(customerDTO.getPassword()));
        user.setName(customerDTO.getName());
        user.setEmail(customerDTO.getEmail());
        user.setRole("CUSTOMER");
        //create customer
        Customer customer = new Customer();
        customer.setPhoneNumber(customerDTO.getPhoneNumber());
        //set customer -> user
        customer.setUser(user);
        //set user -> customer
        user.setCustomer(customer);
        //store user
        userRepository.save(user);
    }
}

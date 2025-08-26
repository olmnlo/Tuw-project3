package org.example.sambank.Service;

import lombok.RequiredArgsConstructor;
import org.example.sambank.Api.ApiException;
import org.example.sambank.DTO.CustomerDTO;
import org.example.sambank.Model.Customer;
import org.example.sambank.Model.User;
import org.example.sambank.Repository.CustomerRepository;
import org.example.sambank.Repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;


    //CUSTOMER
    public Customer customerInfo(Integer customer_id){
        Customer customer = customerRepository.findCustomerById(customer_id);
        if (customer == null){
            throw new ApiException("customer not found");
        }
        return customer;
    }

    //CUSTOMER
    public void updateCustomer(Integer customer_id, Integer user_id, CustomerDTO customerDTO){
        User user = userRepository.findUserById(user_id);
        if (user == null){
            throw new ApiException("user not found");
        }
        Customer customer = customerRepository.findCustomerById(customer_id);
        if (customer == null){
            throw new ApiException("customer not found");
        }
        if (!customer.getUser().equals(user)){
            throw new ApiException("you are not have authority to do change");
        }
        BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
        user.setName(customerDTO.getName());
        user.setUsername(customerDTO.getUsername());
        user.setPassword(bCryptPasswordEncoder.encode(customerDTO.getPassword()));
        user.setEmail(user.getEmail());
        customer.setPhoneNumber(customerDTO.getPhoneNumber());
        customer.setUser(user);
        customerRepository.save(customer);

    }

    //CUSTOMER
    public void deleteCustomer(Integer customer_id, Integer user_id){
        User user = userRepository.findUserById(user_id);
        if (user == null){
            throw new ApiException("user not found");
        }
        Customer customer = customerRepository.findCustomerById(customer_id);
        if (customer == null){
            throw new ApiException("customer not found");
        }
        if (!customer.getUser().equals(user)){
            throw new ApiException("you are not have authority to do change");
        }
        userRepository.delete(user);
    }
}

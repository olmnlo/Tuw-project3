package org.example.sambank.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.sambank.Api.ApiResponse;
import org.example.sambank.DTO.CustomerDTO;
import org.example.sambank.Model.Customer;
import org.example.sambank.Model.User;
import org.example.sambank.Service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    //CUSTOMER
    @GetMapping("/get")
    public ResponseEntity<Customer> getCustomerInfo(@AuthenticationPrincipal User user){
        return ResponseEntity.status(HttpStatus.OK).body(customerService.customerInfo(user.getId()));
    }

    //CUSTOMER
    @PutMapping("/update/{customer_id}")
    public ResponseEntity<ApiResponse> updateCustomer(@AuthenticationPrincipal User user, @PathVariable Integer customer_id, @RequestBody@Valid CustomerDTO customerDTO){
        customerService.updateCustomer(customer_id,user.getId(),customerDTO);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("your information updated successfully"));
    }

    //CUSTOMER
    @DeleteMapping("/delete/{customer_id}")
    public ResponseEntity<ApiResponse> deleteCustomer(@AuthenticationPrincipal User user, @PathVariable Integer customer_id){
        customerService.deleteCustomer(customer_id,user.getId());
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("account deleted successfully"));
    }
}

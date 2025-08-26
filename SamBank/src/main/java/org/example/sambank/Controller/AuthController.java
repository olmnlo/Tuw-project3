package org.example.sambank.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.sambank.Api.ApiResponse;
import org.example.sambank.DTO.CustomerDTO;
import org.example.sambank.DTO.EmployeeDTO;
import org.example.sambank.Model.Account;
import org.example.sambank.Model.User;
import org.example.sambank.Service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    //ADMIN
    @GetMapping("/admin/users")
    public ResponseEntity<List<User>> getAllUsers(@AuthenticationPrincipal User user){
        return ResponseEntity.status(HttpStatus.OK).body(authService.getUsers(user.getId()));
    }

    @GetMapping("/admin/accounts")
    public ResponseEntity<List<Account>> getAllAccounts(@AuthenticationPrincipal User user){
        return ResponseEntity.status(HttpStatus.OK).body(authService.getAccounts(user.getId()));
    }
    //ALL
    @PostMapping("/register/employee")
    public ResponseEntity<ApiResponse> registerEmployee(@RequestBody @Valid EmployeeDTO employeeDTO){
        authService.registerEmployee(employeeDTO);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("employee registered successfully"));
    }
    //ALL
    @PostMapping("/register/customer")
    public ResponseEntity<ApiResponse> registerCustomer(@RequestBody @Valid CustomerDTO customerDTO){
        authService.registerCustomer(customerDTO);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("customer registered successfully"));
    }
}

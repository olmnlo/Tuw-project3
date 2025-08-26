package org.example.sambank.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.sambank.Api.ApiResponse;
import org.example.sambank.DTO.EmployeeDTO;
import org.example.sambank.Model.Employee;
import org.example.sambank.Model.User;
import org.example.sambank.Service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/employee")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    //EMPLOYEE
    @GetMapping("/get")
    public ResponseEntity<Employee> getEmployeeInfo(@AuthenticationPrincipal User user){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.employeeInfo(user.getId()));
    }

    //EMPLOYEE
    @PutMapping("/update/{employee_id}")
    public ResponseEntity<ApiResponse> updateEmployee(@AuthenticationPrincipal User user, @PathVariable Integer employee_id,@RequestBody@Valid EmployeeDTO employeeDTO){
        employeeService.updateEmployee(employee_id,user.getId(),employeeDTO);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("your information updated successfully"));
    }

    //EMPLOYEE
    @DeleteMapping("/delete/{employee_id}")
    public ResponseEntity<ApiResponse> deleteEmployee(@AuthenticationPrincipal User user, @PathVariable Integer employee_id){
        employeeService.deleteEmployee(employee_id,user.getId());
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("account deleted successfully"));
    }


}

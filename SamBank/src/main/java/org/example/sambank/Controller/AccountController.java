package org.example.sambank.Controller;

import lombok.RequiredArgsConstructor;
import org.example.sambank.Api.ApiResponse;
import org.example.sambank.Model.User;
import org.example.sambank.Service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/account")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;

    //CUSTOMER
    @PostMapping("/create")
    public ResponseEntity<ApiResponse> createNewAccount(@AuthenticationPrincipal User user){
        accountService.createNewAccount(user.getId());
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("account created successfully"));
    }


    //ADMIN
    @PostMapping("/active/{account_id}")
    public ResponseEntity<ApiResponse> activateAccount(@AuthenticationPrincipal User user, @PathVariable Integer account_id){
        accountService.ActiveAccount(user.getId(), account_id);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("account activate successfully"));
    }
    //CUSTOMER
    @PostMapping("/deposit/{money}/to/{account_id}")
    public ResponseEntity<ApiResponse> depositMoney(@AuthenticationPrincipal User user, @PathVariable Integer account_id, @PathVariable Double money){
        accountService.depositMoney(user.getId(),account_id,money);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("deposit successfully"));
    }
    //CUSTOMER
    @PostMapping("/withdraw/{money}/to/{account_id}")
    public ResponseEntity<ApiResponse> withdrawMoney(@AuthenticationPrincipal User user, @PathVariable Integer account_id, @PathVariable Double money){
        accountService.withdrawMoney(user.getId(),account_id,money);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("deposit successfully"));
    }
    //CUSTOMER
    @PostMapping("/transfer/{money}/from/{from_account}/to/{to_account}")
    public ResponseEntity<ApiResponse> transferMoney(@AuthenticationPrincipal User user, @PathVariable Integer from_account, @PathVariable Integer to_account, @PathVariable Double money){
        accountService.transferMoney(user.getId(), from_account,to_account,money);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("transfer successfully"));
    }

    //ADMIN
    @PostMapping("/block/{account_id}")
    public ResponseEntity<ApiResponse> blockBankAccount(@AuthenticationPrincipal User user, @PathVariable Integer account_id){
        accountService.blockBankAccount(user.getId(), account_id);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("all accounts related to this account is blocked"));
    }
}

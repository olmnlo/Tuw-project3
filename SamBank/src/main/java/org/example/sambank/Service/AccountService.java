package org.example.sambank.Service;

import lombok.RequiredArgsConstructor;
import org.example.sambank.Api.ApiException;
import org.example.sambank.Model.Account;
import org.example.sambank.Model.Customer;
import org.example.sambank.Model.User;
import org.example.sambank.Repository.AccountRepository;
import org.example.sambank.Repository.CustomerRepository;
import org.example.sambank.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;
    private final CustomerRepository customerRepository;


    //CUSTOMER
    public void createNewAccount(Integer user_id){
        Random rand = new Random();
        StringBuilder accountNumber= new StringBuilder();
        for (int i = 1; i <= 16; i++){
            int n = rand.nextInt(10);
            accountNumber.append(n);
            if (i % 4 == 0 && i != 16) {
                accountNumber.append('-');
            }
        }
        Customer customer = customerRepository.findCustomerById(user_id);
        if (customer == null){
            throw new ApiException("user not found");
        }
        Account account = new Account(null, accountNumber.toString(),0.0,false,customer);
        accountRepository.save(account);
    }

    //ADMIN
    public void ActiveAccount(Integer user_id, Integer account_id){
        User user = userRepository.findUserById(user_id);
        if (user == null){
            throw new ApiException("user not found");
        }
        Account account = accountRepository.findAccountById(account_id);
        if (account == null){
            throw new ApiException("account not found");
        }
        account.setIsActive(true);
        accountRepository.save(account);
    }

    //CUSTOMER
    public void depositMoney(Integer user_id, Integer account_id, Double money){
        User user = userRepository.findUserById(user_id);
        if (user == null){
            throw new ApiException("user not found");
        }
        Account account = accountRepository.findAccountById(account_id);
        if (account == null){
            throw new ApiException("account not found");
        }
        if (account.getCustomer().getId() != user_id){
            throw new ApiException("you are not authorised to do this");
        }
        if (!account.getIsActive()){
            throw new ApiException("account not active");
        }
        account.setBalance(account.getBalance()+money);
        accountRepository.save(account);
    }

    //CUSTOMER
    public void withdrawMoney(Integer user_id, Integer account_id, Double money){
        User user = userRepository.findUserById(user_id);
        if (user == null){
            throw new ApiException("user not found");
        }
        Account account = accountRepository.findAccountById(account_id);
        if (account == null){
            throw new ApiException("account not found");
        }
        if (account.getCustomer().getId() != user_id){
            throw new ApiException("you are not authorised to do this");
        }
        if (!account.getIsActive()){
            throw new ApiException("account not active");
        }
        if (account.getBalance()<money) {
            throw new ApiException("you do not have enough balance");
        }
        account.setBalance(account.getBalance() - money);
        accountRepository.save(account);
    }


    //CUSTOMER
    public void transferMoney(Integer user_id, Integer from_account_id, Integer to_account_id, Double money){
        User user = userRepository.findUserById(user_id);
        if (user == null){
            throw new ApiException("user not found");
        }
        Account fromAccount = accountRepository.findAccountById(from_account_id);
        if (fromAccount == null){
            throw new ApiException("account not found");
        }
        if (fromAccount.getCustomer().getId() != user_id){
            throw new ApiException("you are not authorised to do this");
        }
        if (!fromAccount.getIsActive()){
            throw new ApiException("account not active");
        }
        if (fromAccount.getBalance()<money) {
            throw new ApiException("you do not have enough balance");
        }

        Account toAccount = accountRepository.findAccountById(to_account_id);
        if (toAccount == null){
            throw new ApiException("account not found");
        }
        if (!toAccount.getIsActive()){
            throw new ApiException("account not active");
        }
        toAccount.setBalance(toAccount.getBalance()+money);
        fromAccount.setBalance(fromAccount.getBalance()-money);
        accountRepository.save(toAccount);
        accountRepository.save(fromAccount);
    }

    public void blockBankAccount(Integer user_id, Integer account_id){
        User user = userRepository.findUserById(user_id);
        if (user == null){
            throw new ApiException("user not found");
        }
        Account account = accountRepository.findAccountById(account_id);
        if (account == null){
            throw new ApiException("account not found");
        }
        Customer customer = customerRepository.findCustomerById(account.getCustomer().getId());
        for (Account a : customer.getAccounts()){
            a.setIsActive(false);
            accountRepository.save(a);
        }

    }
}

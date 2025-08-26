package org.example.sambank.Repository;

import org.example.sambank.Model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Integer> {
    Account findAccountById(Integer id);
}

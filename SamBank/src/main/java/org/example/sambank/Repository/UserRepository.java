package org.example.sambank.Repository;

import org.example.sambank.Model.Employee;
import org.example.sambank.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Integer> {
    User findUserByUsername(String username);

    List<User> findUserByRole(String role);

    User findUserById(Integer id);

    User findUserByEmployee(Employee employee);
}

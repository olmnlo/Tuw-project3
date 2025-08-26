package org.example.sambank.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "account number is required")
    @Pattern(regexp = "^[\\d]{4}-[\\d]{4}-[\\d]{4}-[\\d]{4}$")
    @Column(columnDefinition = "varchar(20) unique")
    private String accountNumber;

    @PositiveOrZero(message = "balance cannot be negative")
    @NotNull(message = "balance is required")
    @Column(columnDefinition = "double not null default(0.0)")
    private Double balance = 0.0;

    private Boolean isActive = false;

    @ManyToOne
    @JsonIgnore
    private Customer customer;
}

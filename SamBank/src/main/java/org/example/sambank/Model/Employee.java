package org.example.sambank.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Employee {

    @Id
    private Integer id;

    @Column(columnDefinition = "varchar(100)")
    private String position;

    @Column(columnDefinition = "double default(0)")
    private Double salary;

    @OneToOne
    @MapsId
    private User user;
}

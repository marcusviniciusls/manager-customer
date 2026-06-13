package com.fiap.manager_customer.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "customers")
@NoArgsConstructor
@Builder
@Data
@AllArgsConstructor
public class Customer {

    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private String documentNumber;
    private String telephone;
    private String email;

    @ManyToOne
    private TypeCustomer typeCustomer;
}

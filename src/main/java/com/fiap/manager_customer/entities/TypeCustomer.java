package com.fiap.manager_customer.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "type_customers")
@NoArgsConstructor
@Builder
@Data
@AllArgsConstructor
public class TypeCustomer {

    @Id
    @GeneratedValue
    private Long id;
    private String typeCustomer;

    public TypeCustomer(String typeCustomer) {
        this.typeCustomer = typeCustomer;
    }
}

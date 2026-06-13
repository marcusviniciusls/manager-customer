package com.fiap.manager_customer.repository;

import com.fiap.manager_customer.entities.TypeCustomer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TypeCustomerRepository
        extends JpaRepository<TypeCustomer, Long> {
}

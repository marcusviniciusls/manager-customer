package com.fiap.manager_customer.repository;

import com.fiap.manager_customer.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository
<Customer, Long>{
}

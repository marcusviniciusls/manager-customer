package com.fiap.manager_customer.config;

import com.fiap.manager_customer.entities.Customer;
import com.fiap.manager_customer.entities.TypeCustomer;
import com.fiap.manager_customer.repository.CustomerRepository;
import com.fiap.manager_customer.repository.TypeCustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private TypeCustomerRepository typeCustomerRepository;

    @Override
    public void run(String... args) throws Exception {
        TypeCustomer fisica = new TypeCustomer("Fisica");
        TypeCustomer juridica = new TypeCustomer("Juridica");

        typeCustomerRepository.save(fisica);
        typeCustomerRepository.save(juridica);

        Customer customerFisica = Customer.builder()
                .name("Adriano Silva")
                .email("teste@teste.com.br")
                .documentNumber("46751899890")
                .telephone("11993527709")
                .typeCustomer(fisica)
                .build();

        Customer customerJuridica = Customer.builder()
                .name("Empresa Textil")
                .email("empresa.textil@teste.com.br")
                .documentNumber("82705674000156")
                .telephone("1980738932")
                .typeCustomer(juridica)
                .build();

        customerRepository.save(customerFisica);
        customerRepository.save(customerJuridica);
    }
}

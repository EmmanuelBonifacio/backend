package br.com.saasplatform.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.saasplatform.backend.model.CustomerModel;


public interface CustomerRepository extends JpaRepository<CustomerModel, Long> {
}

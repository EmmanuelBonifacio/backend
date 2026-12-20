package br.com.saasplatform.backend.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import br.com.saasplatform.backend.model.CustomerModel;
import br.com.saasplatform.backend.repository.CustomerRepository;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerRepository repository;

    public CustomerController(CustomerRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<CustomerModel> list() {
        return repository.findAll();
    }

    @PostMapping
    public CustomerModel create(@Valid @RequestBody CustomerModel customer) {
        return repository.save(customer);
    }
}
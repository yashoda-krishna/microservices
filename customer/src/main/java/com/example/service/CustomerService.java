package com.example.service;


import com.example.dto.BankRequestDTO;
import com.example.dto.BankResponseDTO;
import com.example.dto.CustomerBankTransactionDTO;
import com.example.entity.Customer;
import com.example.repositoy.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final RestTemplate restTemplate;

    private static final String BANK_SERVICE_URL = "http://localhost:9093/bank/with-transactions";

    public CustomerService(CustomerRepository customerRepository, RestTemplate restTemplate) {
        this.customerRepository = customerRepository;
        this.restTemplate = restTemplate;
    }

    // Save Customer only
    public Customer saveCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    // Save Customer + Bank + Transactions
    public BankResponseDTO saveCustomerBankTransactions(CustomerBankTransactionDTO dto) {
        // 1️⃣ Save Customer locally
        Customer customer = new Customer();
        customer.setName(dto.getName());
        customer.setEmail(dto.getEmail());
        customer.setPhone(dto.getPhone());
        customerRepository.save(customer);

        // 2️⃣ Prepare BankRequestDTO
        BankRequestDTO bankRequest = new BankRequestDTO();
        bankRequest.setCustomerId(dto.getCustomerId());
        bankRequest.setBalance(dto.getBalance());
        bankRequest.setTransactions(dto.getTransactions());

        // 3️⃣ Send Bank + Transactions to Bank service
        return restTemplate.postForObject(BANK_SERVICE_URL, bankRequest, BankResponseDTO.class);
    }

    public java.util.List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
}

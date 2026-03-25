package ca.lazanomentsoa.ebankservice.services;

import ca.lazanomentsoa.ebankservice.entities.BankAccount;
import ca.lazanomentsoa.ebankservice.feign.CustomerRestClient;
import ca.lazanomentsoa.ebankservice.model.Customer;
import ca.lazanomentsoa.ebankservice.repository.BankAccountRepository;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class EBankService {
    private BankAccountRepository bankAccountRepository;
    private CustomerRestClient customerRestClient;
    public EBankService(BankAccountRepository bankAccountRepository, CustomerRestClient customerRestClient) {
        this.bankAccountRepository = bankAccountRepository;
        this.customerRestClient = customerRestClient;
    }

    @McpTool(description = "Get all Bank accounts")
    public List<BankAccount> getAllBankAccounts(){
        return bankAccountRepository.findAll();
    }

    @McpTool(description = "Get a bank account by id")
    public BankAccount getBanckAccountById(@McpToolParam(description = "The bank account id") String id){
        BankAccount bankAccount=  (BankAccount) bankAccountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not fount"));

        bankAccount.setCustomer(customerRestClient.getCustomerById(bankAccount.getCustomerId()));

        return bankAccount;
    }

    @McpTool(description = "Save a new bank account")
    public BankAccount saveAccount(@McpToolParam(description = "The bank account to save (balance, type, customerId)") BankAccount bankAccount){
        try {
            Customer customer = customerRestClient.getCustomerById(bankAccount.getCustomerId());
            bankAccount.setId(UUID.randomUUID().toString());
            bankAccount.setCreatedAt(new Date());
            return bankAccountRepository.save(bankAccount);
        }catch (Exception e){
            throw new RuntimeException("Saving account failed " + e.getMessage());
        }

    }
}

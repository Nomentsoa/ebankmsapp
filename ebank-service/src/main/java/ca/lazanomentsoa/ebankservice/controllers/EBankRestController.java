package ca.lazanomentsoa.ebankservice.controllers;

import ca.lazanomentsoa.ebankservice.entities.BankAccount;
import ca.lazanomentsoa.ebankservice.services.EBankService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EBankRestController {

    private EBankService ebankService;
    public EBankRestController(EBankService ebankService) {
        this.ebankService = ebankService;
    }

    @GetMapping("/accounts")
    public List<BankAccount> getAllBankAccounts(){
        return ebankService.getAllBankAccounts();
    }

    @GetMapping("/accounts/{id}")
    public BankAccount getBanckAccountById(@PathVariable String id){
        return ebankService.getBanckAccountById(id);
    }

    @PostMapping("/accounts")
    public BankAccount save(@RequestBody BankAccount bankAccount){
        return ebankService.saveAccount(bankAccount);
    }
}

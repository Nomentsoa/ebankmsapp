package ca.lazanomentsoa.ebankservice.repository;

import ca.lazanomentsoa.ebankservice.entities.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BankAccountRepository extends JpaRepository<BankAccount, Long> {

    List<BankAccount> findByCustomerId(Long id);

    Optional<Object> findById(String id);
}

package ca.lazanomentsoa.customer.repository;

import ca.lazanomentsoa.customer.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CustomerRepository extends JpaRepository<Customer, Long> {
}

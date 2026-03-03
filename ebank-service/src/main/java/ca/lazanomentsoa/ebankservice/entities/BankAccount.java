package ca.lazanomentsoa.ebankservice.entities;

import ca.lazanomentsoa.ebankservice.model.Customer;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class BankAccount {

    @Id
    private String id;
    private Date createdAt;
    private double balance;
    private String type;
    private long customerId;

    @Transient // pour ne pas le presenter dans la base de donnee
    private Customer customer;
}

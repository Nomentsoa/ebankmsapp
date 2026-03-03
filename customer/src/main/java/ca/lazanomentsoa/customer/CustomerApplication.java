package ca.lazanomentsoa.customer;

import ca.lazanomentsoa.customer.entities.Customer;
import ca.lazanomentsoa.customer.service.CustomerService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CustomerApplication {

	public static void main(String[] args) {
		SpringApplication.run(CustomerApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(CustomerService customerService){
		return args -> {
			List<String> names = List.of("Laza", "Nomentsoa", "Sedera");
			names.forEach(name -> {
				customerService.saveCustomer(Customer.builder()
						.name(name).email(name+"@gmail.com")
						.build());
			});
		};
	}

}

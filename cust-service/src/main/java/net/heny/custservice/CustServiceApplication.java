package net.heny.custservice;

import jakarta.persistence.GeneratedValue;
import net.heny.custservice.config.GlobalConfig;
import net.heny.custservice.entities.Customer;
import net.heny.custservice.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.List;

@SpringBootApplication
@EnableConfigurationProperties(GlobalConfig.class)
public class CustServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CustServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(CustomerRepository customerRepository){
		return args -> {
			Customer c1 = new Customer();

			c1.setFirstName("nguetcheu");
			c1.setLastName("liliane");
			c1.setEmail("lili@gmail.com");
			customerRepository.save(c1);

			Customer c2 = new Customer();
			c2.setFirstName("baby");
			c2.setLastName("olivier");
			c2.setEmail("pandja@gmail.com");
			customerRepository.save(c2);


        };


	}

}


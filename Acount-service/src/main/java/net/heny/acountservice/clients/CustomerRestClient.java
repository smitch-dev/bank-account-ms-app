package net.heny.acountservice.clients;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import net.heny.acountservice.model.Customer;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "CUST-SERVICE")
public interface CustomerRestClient {
    @GetMapping("/customers/{id}")
    @CircuitBreaker(name = "customerService", fallbackMethod = "getDefaultCustomer")
    Customer findCustomerById(@PathVariable Long id);

    @GetMapping("/customers")
    @CircuitBreaker(name = "customerService", fallbackMethod = "getAllCustomer")
    List<Customer> allCustomers();

    default Customer getDefaultCustomer(Long id, Exception exception){
        Customer c1 = new Customer();
        c1.setId(id);
        c1.setFirstName("not available");
        c1.setLastName("not available");
        c1.setEmail("not available");
        return c1;
    }

    default List<Customer> getAllCustomer(Exception exception){
        return List.of();
    }
}

package lab.camt.domain.repository;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import th.camt.domain.repository.CustomerRepository;
import th.camt.domain.Customer;

@DataJpaTest
public class CustomerRepositoryTest {

    @Autowired
    CustomerRepository customerRepository;

    @BeforeEach
    public void setUp() {
        customerRepository.save(new Customer(null, "John Doe", "john.doe@example.com", null));
        customerRepository.save(new Customer(null, "Jane Smith", "jane.smith@example.com", null));
    }

    @Test
    public void testFindByName() {
        Optional<Customer> customers = customerRepository.findByName("John Doe");
        assertTrue(customers.isPresent());
        assertEquals("john.doe@example.com", customers.get().getEmail());
    }

    @Test
    public void testCreateCustomer() {
        Customer customer = new Customer(null, "Mike Johnson", "mike.johnson@example.com", null);
        customerRepository.save(customer);

        Optional<Customer> customers = customerRepository.findByName("Mike Johnson");
        assertTrue(customers.isPresent());
        assertEquals("mike.johnson@example.com", customers.get().getEmail());
    }

    @Test
    public void testDeleteCustomer() {
        customerRepository.deleteAll();
        List<Customer> customers = customerRepository.findAll();
        assertEquals(0, customers.size());
    }
}
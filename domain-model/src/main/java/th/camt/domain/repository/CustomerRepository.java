package th.camt.domain.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import th.camt.domain.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Optional<Customer> findByName(String name);

}

package dio.marketplace.ticketing.application;

import dio.marketplace.common.infrastructure.event.dto.CustomerCreated;
import dio.marketplace.ticketing.domain.Customer;
import dio.marketplace.ticketing.domain.CustomerRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateEventUseCase {
    private final CustomerRepository customerRepository;

    public CreateEventUseCase(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public void execute(CustomerCreated event) {
        var customer = new Customer(event.id(), event.name());
        customerRepository.save(customer);
    }
}

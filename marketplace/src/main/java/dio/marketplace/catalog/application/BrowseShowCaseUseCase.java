package dio.marketplace.catalog.application;

import dio.marketplace.catalog.domain.EventMetadataRepository;
import dio.marketplace.catalog.domain.EventRepository;
import org.springframework.stereotype.Service;

@Service
public class BrowserShowCaseUseCase {
    private final EventRepository eventRepository;
    private final EventMetadataRepository eventMetadataRepository;

    public BrowserShowCaseUseCase(EventRepository eventRepository, EventMetadataRepository eventMetadataRepository) {
        this.eventRepository = eventRepository;
        this.eventMetadataRepository = eventMetadataRepository;
    }

    public void execute() {
        var events = eventRepository.findAll()
                .stream()
                .map(event -> );
    }
}

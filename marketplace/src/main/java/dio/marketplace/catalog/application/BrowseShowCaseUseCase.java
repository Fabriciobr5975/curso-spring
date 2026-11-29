package dio.marketplace.catalog.application;

import dio.marketplace.catalog.application.dto.EventOutput;
import dio.marketplace.catalog.domain.EventRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class BrowseShowCaseUseCase {
    private static final Logger logger = LoggerFactory.getLogger(BrowseShowCaseUseCase.class);

    private final EventRepository eventRepository;
    private final EventEnricher eventEnricher;

    public BrowseShowCaseUseCase(EventRepository eventRepository, EventEnricher eventEnricher) {
        this.eventRepository = eventRepository;
        this.eventEnricher = eventEnricher;
    }

    @Cacheable(value = "showcase", unless = "#result.isEmpty()") // Permite várias ‘interfaces’ de cache
    public List<EventOutput> execute() {
        var futures = eventRepository.findAll()
                .stream()
                .map(eventEnricher::enricher)
                .toList();

        var events = futures.stream()
                .map(CompletableFuture::join) // Pegar todos e executar em paralelo
                .map(EventOutput::from)
                .toList();

        logger.info("{} events enriched", events.size());

        return events;
    }

}

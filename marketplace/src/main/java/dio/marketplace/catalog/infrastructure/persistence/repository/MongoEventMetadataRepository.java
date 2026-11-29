package dio.marketplace.catalog.infrastructure.persistence.repository;

import dio.marketplace.catalog.domain.EventId;
import dio.marketplace.catalog.domain.EventMetadata;
import dio.marketplace.catalog.domain.EventMetadataRepository;
import dio.marketplace.catalog.domain.Seat;
import dio.marketplace.catalog.domain.SeatId;
import dio.marketplace.catalog.domain.Sector;
import dio.marketplace.catalog.domain.SectorId;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Repository
public class MongoEventMetadataRepository implements EventMetadataRepository {
    private final EventMetadataEntityRepository eventMetadataEntityRepository;

    public MongoEventMetadataRepository(EventMetadataEntityRepository eventMetadataRepository) {
        this.eventMetadataEntityRepository = eventMetadataRepository;
    }

    private static EventMetadata mapper(dio.marketplace.catalog.infrastructure.persistence.entity.EventMetadata eventMetadata) {
        var sectors = eventMetadata.getSectors().stream()
                .map(MongoEventMetadataRepository::mapper)
                .collect(Collectors.toMap(
                        sector -> sector.getId().name(),
                        Function.identity()
                ));

        var seats = eventMetadata.getSeats().stream()
                .map(MongoEventMetadataRepository::mapper)
                .collect(Collectors.groupingBy(
                        seat -> sectors.get(seat.getSectorId().name())
                ));


        return new EventMetadata(
                eventMetadata.getEventDescription(),
                eventMetadata.getTechnicalRequirements(),
                seats);
    }

    @Override
    public Optional<EventMetadata> findById(EventId eventId) {
        return eventMetadataEntityRepository.findByEventId(eventId.id())
                .map(MongoEventMetadataRepository::mapper);
    }

    private static Seat mapper(dio.marketplace.catalog.infrastructure.persistence.entity.EventMetadata.Seat seat) {
        return new Seat(new SeatId(seat.getCode()), new SectorId(seat.getSectorName()));
    }

    private static Sector mapper(dio.marketplace.catalog.infrastructure.persistence.entity.EventMetadata.Sector sector) {
        return new Sector(new SectorId(sector.getName()), sector.getPrice());
    }
}

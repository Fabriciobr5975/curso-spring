package dio.marketplace.ticketing.domain;

public class SeatNotFoundExpection extends Throwable {
    public SeatNotFoundExpection(EventId eventId, SeatId seatId) {
        super("Seat with id " + seatId + " not found");
    }
}

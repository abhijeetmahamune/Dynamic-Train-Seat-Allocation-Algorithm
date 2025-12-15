import java.util.*;

public class SeatAllocator {

    List<Seat> seats = new ArrayList<>();
    Queue<Seat> availableSeats = new LinkedList<>();

    public SeatAllocator() {
        for (int i = 1; i <= 72; i++) {
            String berth = (i % 8 == 1 || i % 8 == 4) ? "LOWER" : "OTHER";
            Seat seat = new Seat(i, berth);
            seats.add(seat);
            availableSeats.add(seat);
        }
    }

    public Seat allocateSeat(Passenger p, boolean isNight) {
        for (Seat seat : seats) {
            if (!seat.occupied) {
                if (isNight && p.age >= 60 && seat.berthType.equals("LOWER")) {
                    seat.occupied = true;
                    return seat;
                }
            }
        }

        Seat seat = availableSeats.poll();
        if (seat != null) {
            seat.occupied = true;
        }
        return seat;
    }
}

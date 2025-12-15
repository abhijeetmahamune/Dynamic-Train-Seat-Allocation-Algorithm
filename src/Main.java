public class Main {
    public static void main(String[] args) {
        SeatAllocator allocator = new SeatAllocator();

        Passenger p1 = new Passenger(65, "LOWER");
        Passenger p2 = new Passenger(25, "ANY");

        System.out.println("Allocated Seat: " + allocator.allocateSeat(p1, true).seatNumber);
        System.out.println("Allocated Seat: " + allocator.allocateSeat(p2, false).seatNumber);
    }
}

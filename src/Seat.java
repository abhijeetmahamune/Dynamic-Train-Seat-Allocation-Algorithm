public class Seat {
    int seatNumber;
    String berthType;
    boolean occupied;

    public Seat(int seatNumber, String berthType) {
        this.seatNumber = seatNumber;
        this.berthType = berthType;
        this.occupied = false;
    }
}

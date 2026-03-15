class HotelBooking {
    String guestName;
    String roomType;
    int nights;

    HotelBooking() {
        guestName = "Unknown Guest";
        roomType = "Standard";
        nights = 1;
    }

    HotelBooking(String guestName, String roomType, int nights) {
        this.guestName = guestName;
        this.roomType = roomType;
        this.nights = nights;
    }

    HotelBooking(HotelBooking booking) {
        this.guestName = booking.guestName;
        this.roomType = booking.roomType;
        this.nights = booking.nights;
    }

    void displayBooking() {
        System.out.println("Guest Name: " + guestName);
        System.out.println("Room Type: " + roomType);
        System.out.println("Number of Nights: " + nights);
        System.out.println("----------------------------");
    }

    public static void main(String[] args) {

        HotelBooking booking1 = new HotelBooking();
        booking1.displayBooking();

        HotelBooking booking2 = new HotelBooking("Priya Sharma", "Deluxe", 3);
        booking2.displayBooking();

        HotelBooking booking3 = new HotelBooking(booking2);
        booking3.displayBooking();
    }
}
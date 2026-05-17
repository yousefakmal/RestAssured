package Pojo.ResponseClasses;

import Pojo.CommonClasses.BookingIDs;

import java.util.List;

public class GetBookingIDResponse {
    private List<BookingIDs> bookings;

    public List<BookingIDs> getBookings() {
        return bookings;
    }

    public void setBookings(List<BookingIDs> bookings) {
        this.bookings = bookings;
    }
}

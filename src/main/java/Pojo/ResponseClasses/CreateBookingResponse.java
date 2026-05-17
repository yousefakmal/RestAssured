package Pojo.ResponseClasses;

import Pojo.CommonClasses.RequestBodyClass;

public class CreateBookingResponse {
    private int bookingid;
    private RequestBodyClass booking;

    public int getBookingid() {
        return bookingid;
    }

    public void setBookingid(int bookingid) {
        this.bookingid = bookingid;
    }

    public RequestBodyClass getBooking() {
        return booking;
    }

    public void setBooking(RequestBodyClass booking) {
        this.booking = booking;
    }
}

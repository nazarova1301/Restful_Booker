package tests;

import config.BaseTest;
import enums.Status;
import models.Booking;
import org.testng.annotations.Test;
import utils.TestDataFactory;

import static org.hamcrest.Matchers.*;

public class BookingGetTest extends BaseTest {

    @Test
    public void checkGetBookingList() {
        bookingClient.getBookingList()
                .then()
                .statusCode(Status.OK.getCode())
                .body("$", not(empty()));
    }

    @Test
    public void checkGetBookingById() {
        Booking booking = TestDataFactory.createBooking();
        int bookingId = createBookingAndGetId(booking);

        bookingClient.getBookingId(bookingId)
                .then()
                .statusCode(Status.OK.getCode())
                .body("firstname", equalTo(booking.getFirstname()))
                .body("lastname", equalTo(booking.getLastname()))
                .body("totalprice", equalTo(booking.getTotalprice()));
    }

    @Test
    public void checkGetNotExistBooking() {

        bookingClient.getBookingId(0)
                .then()
                .statusCode(Status.NOT_FOUND.getCode());
    }
}

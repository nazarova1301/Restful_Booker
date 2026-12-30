package config;

import clients.AuthClient;
import clients.BookingClient;
import enums.Status;
import models.Booking;
import org.testng.annotations.BeforeClass;
import utils.TestDataFactory;

public class BaseTest {
    protected BookingClient bookingClient;
    protected AuthClient authClient;

    @BeforeClass
    public void setUp() {
        bookingClient = new BookingClient();
        authClient = new AuthClient();
    }

    protected String getAuthToken() {

        return authClient.getToken(TestDataFactory.validCredentials());
    }

    protected int createBookingAndGetId(Booking booking) {

        return bookingClient.createBooking(booking)
                .then()
                .statusCode(Status.OK.getCode())
                .extract()
                .path("bookingid");
    }

    protected int createDefaultBookingAndGetId() {

        return createBookingAndGetId(TestDataFactory.createBooking());
    }
}

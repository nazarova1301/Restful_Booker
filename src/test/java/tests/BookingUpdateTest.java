package tests;

import config.BaseTest;
import enums.Status;
import models.Booking;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.TestDataFactory;

import java.util.Map;

import static org.hamcrest.Matchers.equalTo;

public class BookingUpdateTest extends BaseTest {
    private int bookingId;
    private String token;

    @BeforeMethod
    public void prepareBooking() {
        bookingId = createDefaultBookingAndGetId();
        token = getAuthToken();
    }

    @Test
    public void checkUpdateBooking() {
        Booking updated = TestDataFactory.updateBooking();

        bookingClient.updateBooking(bookingId, token, updated)
                .then()
                .statusCode(Status.OK.getCode())
                .body("firstname", equalTo(updated.getFirstname()))
                .body("lastname", equalTo(updated.getLastname()));

        bookingClient.getBookingId(bookingId)
                .then()
                .statusCode(Status.OK.getCode())
                .body("firstname", equalTo(updated.getFirstname()))
                .body("totalprice", equalTo(updated.getTotalprice()));
    }

    @Test
    public void checkPartialUpdateBooking() {
        Map<String, Object> updates = TestDataFactory.partialUpdateBooking();

        bookingClient.partialUpdateBooking(bookingId, token, updates)
                .then()
                .statusCode(Status.OK.getCode())
                .body("firstname", equalTo(updates.get("firstname")));

        bookingClient.getBookingId(bookingId)
                .then()
                .statusCode(Status.OK.getCode())
                .body("lastname", equalTo(updates.get("lastname")));
    }
}

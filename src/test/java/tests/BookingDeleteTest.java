package tests;

import config.BaseTest;
import enums.Status;
import org.testng.annotations.Test;

public class BookingDeleteTest extends BaseTest {

    @Test
    public void checkDeleteBooking() {
        int bookingId = createDefaultBookingAndGetId();
        String token = getAuthToken();

        bookingClient.deleteBooking(bookingId, token)
                .then()
                .statusCode(Status.CREATED.getCode());

        bookingClient.getBookingId(bookingId)
                .then()
                .statusCode(Status.NOT_FOUND.getCode());
    }
}

package tests;

import config.BaseTest;
import enums.Status;
import io.restassured.response.Response;
import models.Booking;
import org.testng.annotations.Test;
import utils.TestDataFactory;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class BookingCreateTest extends BaseTest {

    @Test
    public void checkCreateBooking() {
        Booking booking = TestDataFactory.createBooking();
        Response response = bookingClient.createBooking(booking);

        response.then()
                .statusCode(Status.OK.getCode())
                .body("bookingid", notNullValue())
                .body("booking.firstname", equalTo(booking.getFirstname()))
                .body("booking.lastname", equalTo(booking.getLastname()))
                .body("booking.totalprice", equalTo(booking.getTotalprice()))
                .body("booking.depositpaid", equalTo(booking.isDepositpaid()));
    }
}

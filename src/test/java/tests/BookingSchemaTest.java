package tests;

import clients.AuthClient;
import clients.BookingClient;
import enums.Status;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import utils.TestDataFactory;
import validators.AuthValidator;
import validators.BookingValidator;

public class BookingSchemaTest {
    private final AuthClient authClient = new AuthClient();
    private final BookingClient bookingClient = new BookingClient();
    private final AuthValidator authValidator = new AuthValidator();
    private final BookingValidator bookingValidator = new BookingValidator();

    @Test
    public void checkValidateAuthTokenSchema() {
        Response response = authClient.createToken(TestDataFactory.validCredentials());

        authValidator.validateTokenSchema(response, Status.OK);
        authValidator.validateHeaders(response);
        authValidator.validateKeys(response);
        authValidator.validateRegex(response.getBody().asString());
    }

    @Test
    public void checkValidateGetBookingListSchema() {
        Response response = bookingClient.getBookingList();

        bookingValidator.validateBookingIdsSchema(response, Status.OK);
        bookingValidator.validateHeaders(response);
    }

    @Test
    public void checkValidateGetBookingByIdSchema() {
        int id = bookingClient.createBooking(TestDataFactory.createBooking())
                .then()
                .statusCode(Status.OK.getCode())
                .extract()
                .path("bookingid");

        Response response = bookingClient.getBookingId(id);

        bookingValidator.validateBookingSchema(response, Status.OK);
        bookingValidator.validateHeaders(response);
        bookingValidator.validateKeys(response);
    }

    @Test
    public void checkValidateCreateBookingSchema() {
        Response response = bookingClient.createBooking(TestDataFactory.createBooking());

        bookingValidator.validateCreateBookingSchema(response, Status.OK);
        bookingValidator.validateHeaders(response);
    }

    @Test
    public void checkValidateUpdateBookingSchema() {
        int id = bookingClient.createBooking(TestDataFactory.createBooking())
                .then()
                .statusCode(Status.OK.getCode())
                .extract()
                .path("bookingid");

        String token = authClient.getToken(TestDataFactory.validCredentials());

        Response response = bookingClient.updateBooking(id, token, TestDataFactory.updateBooking());

        bookingValidator.validateBookingSchema(response, Status.OK);
        bookingValidator.validateHeaders(response);
        bookingValidator.validateKeys(response);
    }
}

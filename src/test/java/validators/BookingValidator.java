package validators;

import enums.Status;
import io.restassured.response.Response;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasKey;

public class BookingValidator {

    public void validateBookingIdsSchema(Response response, Status status) {
        response
                .then()
                .statusCode(status.getCode())
                .body(matchesJsonSchemaInClasspath("schemas/booking_ids_schema.json"));
    }

    public void validateBookingSchema(Response response, Status status) {
        response
                .then()
                .statusCode(status.getCode())
                .body(matchesJsonSchemaInClasspath("schemas/booking_schema.json"));
    }

    public void validateCreateBookingSchema(Response response, Status status) {
        response
                .then()
                .statusCode(status.getCode())
                .body(matchesJsonSchemaInClasspath("schemas/create_booking_schema.json"));
    }

    public void validateHeaders(Response response) {
        response
                .then()
                .header("Content-Type", containsString("application/json; charset=utf-8"));
    }

    public void validateKeys(Response response) {
        response
                .then()
                .body("$", hasKey("firstname"))
                .body("$", hasKey("totalprice"));
    }
}

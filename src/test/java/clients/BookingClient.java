package clients;

import io.restassured.response.Response;
import models.Booking;
import specs.Specifications;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class BookingClient {

    public Response getBookingList() {

        return given()
                .spec(Specifications.requestSpec())
                .when()
                .get("/booking");
    }

    public Response getBookingId(int bookingId) {

        return given()
                .spec(Specifications.requestSpec())
                .pathParam("id", bookingId)
                .when()
                .get("/booking/{id}");
    }

    public Response createBooking(Booking booking) {

        return given()
                .spec(Specifications.requestSpec())
                .body(booking)
                .when()
                .post("/booking");

    }

    public Response updateBooking(int bookingId, String token, Booking booking) {

        return given()
                .spec(Specifications.requestSpec())
                .cookie("token", token)
                .pathParam("id", bookingId)
                .body(booking)
                .when()
                .put("/booking/{id}");
    }

    public Response partialUpdateBooking(int bookingId, String token, Map<String, Object> updates) {

        return given()
                .spec(Specifications.requestSpec())
                .cookie("token", token)
                .pathParam("id", bookingId)
                .body(updates)
                .when()
                .patch("/booking/{id}");
    }

    public Response deleteBooking(int bookingId, String token) {

        return given()
                .spec(Specifications.requestSpec())
                .cookie("token", token)
                .pathParam("id", bookingId)
                .when()
                .delete("/booking/{id}");
    }
}

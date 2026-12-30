package utils;

import models.AuthRequest;
import models.Booking;
import models.BookingDates;

import java.util.Map;

public class TestDataFactory {
    private static final String ADMIN_USER = "admin";
    private static final String ADMIN_PASSWORD = "password123";

    public static AuthRequest validCredentials() {

        return new AuthRequest(ADMIN_USER, ADMIN_PASSWORD);
    }

    public static Booking createBooking() {

        return new Booking("Jim", "Brown", 111, true,
                new BookingDates("2027-01-01", "2028-01-01"), "Breakfast");
    }

    public static Booking updateBooking() {

        return new Booking("James", "Carrey", 250, true,
                new BookingDates("2027-01-01", "2027-01-15"), "Breakfast");
    }

    public static Map<String, Object> partialUpdateBooking() {
        return Map.of(
                "firstname", "James",
                "lastname", "Brown"
        );
    }
}

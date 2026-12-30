package models;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class BookingResponse {
    private int bookingId;
    private Booking booking;
}

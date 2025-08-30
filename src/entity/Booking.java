package entity;

import java.time.LocalDateTime;

public class Booking {
    private int bookingId;
    private int userId;
    private int showId;
    private int seatsBooked;
    private LocalDateTime bookingTime;
    private BookingStatus status;


    public Booking() {
        this.bookingTime = LocalDateTime.now();
        this.status = BookingStatus.BOOKED;
    }


    public Booking(int userId, int showId, int seatsBooked) {
        this.userId = userId;
        this.showId = showId;
        this.seatsBooked = seatsBooked;
        this.bookingTime = LocalDateTime.now();
        this.status = BookingStatus.BOOKED;
    }


    public Booking(int bookingId, int userId, int showId, int seatsBooked, LocalDateTime bookingTime, BookingStatus status) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.showId = showId;
        this.seatsBooked = seatsBooked;
        this.bookingTime = bookingTime;
        this.status = status;
    }

    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getShowId() { return showId; }
    public void setShowId(int showId) { this.showId = showId; }

    public int getSeatsBooked() { return seatsBooked; }
    public void setSeatsBooked(int seatsBooked) { this.seatsBooked = seatsBooked; }

    public LocalDateTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }

    public BookingStatus getStatus() { return status; }
    public void setStatus(BookingStatus status) { this.status = status; }

    @Override
    public String toString() {
        return "Booking{" +
                "bookingId=" + bookingId +
                ", userId=" + userId +
                ", showId=" + showId +
                ", seatsBooked=" + seatsBooked +
                ", bookingTime=" + bookingTime +
                ", status=" + status +
                '}';
    }
}
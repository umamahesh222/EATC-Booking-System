package model;

public class Booking {

    private int bookingId;
    private Student student;
    private Lesson lesson;
    private BookingStatus status;

    public Booking(int bookingId, Student student, Lesson lesson) {
        this.bookingId = bookingId;
        this.student = student;
        this.lesson = lesson;
        this.status = BookingStatus.BOOKED;
    }

    public int getBookingId() {
        return bookingId;
    }

    public Student getStudent() {
        return student;
    }

    public Lesson getLesson() {
        return lesson;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void cancelBooking() {
        status = BookingStatus.CANCELLED;
    }

    public void attendLesson() {
        status = BookingStatus.ATTENDED;
    }
}
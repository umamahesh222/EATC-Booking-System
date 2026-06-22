package service;

import model.*;

import java.util.List;

public class BookingService {

    public boolean bookLesson(Student student, Lesson lesson, int bookingId) {

        if (lesson.isFull()) {
            return false;
        }

        Booking booking = new Booking(bookingId, student, lesson);

        return lesson.addBooking(booking);
    }

    public boolean changeBooking(Booking booking, Lesson newLesson) {

        Lesson oldLesson = booking.getLesson();

        if (oldLesson.getSubject() != newLesson.getSubject()) {
            return false;
        }

        if (newLesson.isFull()) {
            return false;
        }

        oldLesson.removeBooking(booking);

        Booking newBooking = new Booking(
                booking.getBookingId(),
                booking.getStudent(),
                newLesson);

        newLesson.addBooking(newBooking);

        return true;
    }

    public void cancelBooking(Booking booking) {
        booking.cancelBooking();
        booking.getLesson().removeBooking(booking);
    }

    public void checkInStudent(Booking booking) {
        booking.attendLesson();
    }

    public boolean hasTimeConflict(Student student,
                                   Lesson newLesson,
                                   List<Lesson> lessons) {

        for (Lesson lesson : lessons) {

            for (Booking booking : lesson.getBookings()) {

                if (booking.getStudent().getStudentId()
                        == student.getStudentId()) {

                    if (lesson.getDate()
                            .equals(newLesson.getDate())
                            &&
                            lesson.getSession()
                                    .equalsIgnoreCase(
                                            newLesson.getSession())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
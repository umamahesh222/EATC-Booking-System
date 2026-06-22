package test;

import model.*;
import org.junit.jupiter.api.Test;
import service.BookingService;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BookingServiceTest {

    @Test
    void testBookLesson() {

        Student student =
                new Student(
                        1,
                        "John",
                        "Male",
                        LocalDate.of(2012,1,1),
                        "London",
                        "12345");

        Lesson lesson =
                new Lesson(
                        1,
                        Subject.MATH,
                        LocalDate.now(),
                        "Morning",
                        30,
                        4);

        BookingService service =
                new BookingService();

        boolean result =
                service.bookLesson(
                        student,
                        lesson,
                        1);

        assertTrue(result);
    }

    @Test
    void testLessonFull() {

        Lesson lesson =
                new Lesson(
                        1,
                        Subject.MATH,
                        LocalDate.now(),
                        "Morning",
                        30,
                        4);

        BookingService service =
                new BookingService();

        for(int i = 1; i <= 4; i++) {

            Student student =
                    new Student(
                            i,
                            "Student"+i,
                            "Male",
                            LocalDate.now(),
                            "Address",
                            "111");

            service.bookLesson(
                    student,
                    lesson,
                    i);
        }

        Student extraStudent =
                new Student(
                        99,
                        "Extra",
                        "Male",
                        LocalDate.now(),
                        "Address",
                        "111");

        boolean result =
                service.bookLesson(
                        extraStudent,
                        lesson,
                        99);

        assertFalse(result);
    }

    @Test
    void testCancelBooking() {

        Student student =
                new Student(
                        1,
                        "John",
                        "Male",
                        LocalDate.now(),
                        "London",
                        "123");

        Lesson lesson =
                new Lesson(
                        1,
                        Subject.MATH,
                        LocalDate.now(),
                        "Morning",
                        30,
                        4);

        Booking booking =
                new Booking(
                        1,
                        student,
                        lesson);

        BookingService service =
                new BookingService();

        service.cancelBooking(booking);

        assertEquals(
                BookingStatus.CANCELLED,
                booking.getStatus());
    }

    @Test
    void testAttendance() {

        Student student =
                new Student(
                        1,
                        "John",
                        "Male",
                        LocalDate.now(),
                        "London",
                        "123");

        Lesson lesson =
                new Lesson(
                        1,
                        Subject.MATH,
                        LocalDate.now(),
                        "Morning",
                        30,
                        4);

        Booking booking =
                new Booking(
                        1,
                        student,
                        lesson);

        BookingService service =
                new BookingService();

        service.checkInStudent(booking);

        assertEquals(
                BookingStatus.ATTENDED,
                booking.getStatus());
    }

    @Test
    void testChangeBooking() {

        Student student =
                new Student(
                        1,
                        "John",
                        "Male",
                        LocalDate.now(),
                        "London",
                        "123");

        Lesson lesson1 =
                new Lesson(
                        1,
                        Subject.MATH,
                        LocalDate.now(),
                        "Morning",
                        30,
                        4);

        Lesson lesson2 =
                new Lesson(
                        2,
                        Subject.MATH,
                        LocalDate.now().plusDays(1),
                        "Afternoon",
                        30,
                        4);

        Booking booking =
                new Booking(
                        1,
                        student,
                        lesson1);

        BookingService service =
                new BookingService();

        boolean result =
                service.changeBooking(
                        booking,
                        lesson2);

        assertTrue(result);
    }

    @Test
    void testInvalidRating() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Review(
                        null,
                        null,
                        6,
                        "Bad"));
    }

    @Test
    void testTimeConflict()     {

        Student student =
                new Student(
                        1,
                        "John",
                        "Male",
                        LocalDate.now(),
                        "London",
                        "123");

        Lesson lesson1 =
                new Lesson(
                        1,
                        Subject.MATH,
                        LocalDate.now(),
                        "Morning",
                        30,
                        4);

        Lesson lesson2 =
                new Lesson(
                        2,
                        Subject.ENGLISH,
                        LocalDate.now(),
                        "Morning",
                        30,
                        4);

        Booking booking =
                new Booking(
                        1,
                        student,
                        lesson1);

        lesson1.addBooking(booking);

        List<Lesson> lessons = new ArrayList<>();
        lessons.add(lesson1);
        lessons.add(lesson2);

        BookingService service =
                new BookingService();

        assertTrue(
                service.hasTimeConflict(
                        student,
                        lesson2,
                        lessons));
    }

}

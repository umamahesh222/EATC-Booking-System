
import model.*;
import service.*;
import util.DataInitializer;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    private static List<Student> students;
    private static List<Lesson> lessons;
    private static List<Booking> bookings;
    private static List<Review> reviews;

    private static BookingService bookingService;
    private static ReportService reportService;

    private static int bookingCounter = 1;

    public static void main(String[] args) {

        students = DataInitializer.createStudents();
        lessons = DataInitializer.createLessons();

        bookings = new ArrayList<>();
        reviews = new ArrayList<>();

        bookingService = new BookingService();
        reportService = new ReportService();

        runMenu();
    }

    private static void runMenu() {

        int choice;

        do {

            System.out.println("\n===== EATC SYSTEM =====");
            System.out.println("1. View Students");
            System.out.println("2. View Lessons");
            System.out.println("3. Book Lesson");
            System.out.println("4. Change Booking");
            System.out.println("5. Cancel Booking");
            System.out.println("6. Check In Student");
            System.out.println("7. Add Review");
            System.out.println("8. Generate Reports");
            System.out.println("9. Exit");

            System.out.print("Choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    viewStudents();
                    break;

                case 2:
                    viewLessons();
                    break;

                case 3:
                    bookLesson();
                    break;

                case 4:
                    changeBooking();
                    break;

                case 5:
                    cancelBooking();
                    break;

                case 6:
                    checkInStudent();
                    break;

                case 7:
                    addReview();
                    break;

                case 8:
                    generateReports();
                    break;

                case 9:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option.");
            }

        } while (choice != 9);
    }

    private static void viewStudents() {

        System.out.println("\nSTUDENT LIST");

        System.out.println("+------------+----------------------+----------+------------+----------------------+------------------+");
        System.out.printf("| %-10s | %-20s | %-8s | %-10s | %-20s | %-16s|%n",
                "Student ID",
                "Name",
                "Gender",
                "DOB",
                "Address",
                "Emergency Contact");

        System.out.println("+------------+----------------------+----------+------------+----------------------+------------------+");

        for (Student s : students) {

            System.out.printf("| %-10d | %-20s | %-8s | %-10s | %-20s | %-16s |%n",
                    s.getStudentId(),
                    s.getName(),
                    s.getGender(),
                    s.getDob(),
                    s.getAddress(),
                    s.getEmergencyContact());
        }

        System.out.println("+------------+----------------------+----------+------------+----------------------+------------------+");
    }

    private static Student findStudent(int studentId) {
        for (Student s : students) {
            if (s.getStudentId() == studentId) {
                return s;
            }
        }
        return null;
    }

    private static Lesson findLesson(int lessonId) {
        for (Lesson l : lessons) {
            if (l.getLessonId() == lessonId) {
                return l;
            }
        }
        return null;
    }

    private static Booking findBooking(int bookingId) {
        for (Booking b : bookings) {
            if (b.getBookingId() == bookingId) {
                return b;
            }
        }
        return null;
    }

    private static void bookLesson() {

        System.out.print("Student ID: ");
        int studentId = scanner.nextInt();

        System.out.print("Lesson ID: ");
        int lessonId = scanner.nextInt();

        Student student = findStudent(studentId);
        Lesson lesson = findLesson(lessonId);

        if(student == null || lesson == null) {
            System.out.println("Invalid ID.");
            return;
        }

        if (bookingService.hasTimeConflict(
                student,
                lesson,
                lessons)) {

            System.out.println(
                    "Booking failed. Time conflict exists.");

            return;
        }

        boolean success =
                bookingService.bookLesson(
                        student,
                        lesson,
                        bookingCounter);

        if(success) {

            Booking booking =
                    new Booking(
                            bookingCounter++,
                            student,
                            lesson);

            bookings.add(booking);

            System.out.println("Booking successful.");
        }
        else {
            System.out.println("Lesson full.");
        }
    }

    private static void cancelBooking() {

        System.out.print("Booking ID: ");
        int bookingId = scanner.nextInt();

        Booking booking = findBooking(bookingId);

        if(booking == null) {
            System.out.println("Booking not found.");
            return;
        }

        bookingService.cancelBooking(booking);

        System.out.println("Booking cancelled.");
    }

    private static void checkInStudent() {

        System.out.print("Booking ID: ");
        int bookingId = scanner.nextInt();

        Booking booking = findBooking(bookingId);

        if(booking == null) {
            System.out.println("Booking not found.");
            return;
        }

        bookingService.checkInStudent(booking);

        System.out.println("Attendance recorded.");
    }

    private static void addReview() {

        System.out.print("Booking ID: ");
        int bookingId = scanner.nextInt();

        scanner.nextLine();

        Booking booking = findBooking(bookingId);

        if(booking == null) {
            System.out.println("Booking not found.");
            return;
        }

        if(booking.getStatus() != BookingStatus.ATTENDED) {

            System.out.println(
                    "Student must attend first.");

            return;
        }

        System.out.print("Rating (1-5): ");
        int rating = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Comment: ");
        String comment = scanner.nextLine();

        Review review =
                new Review(
                        booking.getStudent(),
                        booking.getLesson(),
                        rating,
                        comment);

        reviews.add(review);

        System.out.println("Review added.");
    }

    private static void generateReports() {

        reportService.generateLessonReport(lessons,reviews);

        reportService.generateIncomeReport(lessons);
    }

    private static void changeBooking() {

        System.out.print("Booking ID: ");
        int bookingId = scanner.nextInt();

        System.out.print("New Lesson ID: ");
        int lessonId = scanner.nextInt();

        Booking booking = findBooking(bookingId);
        Lesson newLesson = findLesson(lessonId);

        if (booking == null || newLesson == null) {
            System.out.println("Invalid booking or lesson.");
            return;
        }

        boolean success =
                bookingService.changeBooking(
                        booking,
                        newLesson);

        if(success) {
            System.out.println("Booking changed successfully.");
        }
        else {
            System.out.println(
                    "Change failed. Subject must match and lesson must have space.");
        }
    }

    private static void viewLessons() {

        System.out.println("\nLESSON LIST");

        System.out.println("+-----------+----------------------+------------+------------+--------+");
        System.out.printf("| %-9s | %-20s | %-10s | %-10s | %-6s |%n",
                "Lesson ID",
                "Subject",
                "Date",
                "Time",
                "Price");

        System.out.println("+-----------+----------------------+------------+------------+--------+");
        for (Lesson l : lessons) {

            System.out.printf("| %-9d | %-20s | %-8s | %-5s | £%-4.2f |%n",
                    l.getLessonId(),
                    l.getSubject(),
                    l.getDate(),
                    l.getDate(),
                    l.getPrice());
        }

        System.out.println("+-----------+----------------------+------------+------------+--------+");
    }
}
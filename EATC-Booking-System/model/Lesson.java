package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Lesson {

    private int lessonId;
    private Subject subject;
    private LocalDate date;
    private String session;
    private double price;
    private int maxCapacity;
    private List<Booking> bookings;

    public Lesson(int lessonId, Subject subject, LocalDate date,
                  String session, double price, int maxCapacity) {

        this.lessonId = lessonId;
        this.subject = subject;
        this.date = date;
        this.session = session;
        this.price = price;
        this.maxCapacity = maxCapacity;
        this.bookings = new ArrayList<>();
    }

    public int getLessonId() {
        return lessonId;
    }

    public Subject getSubject() {
        return subject;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getSession() {
        return session;
    }

    public double getPrice() {
        return price;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public boolean isFull() {
        return bookings.size() >= maxCapacity;
    }

    public boolean addBooking(Booking booking) {
        if (!isFull()) {
            bookings.add(booking);
            return true;
        }
        return false;
    }

    public boolean removeBooking(Booking booking) {
        return bookings.remove(booking);
    }

    @Override
    public String toString() {
        return "Lesson ID: " + lessonId +
                ", Subject: " + subject +
                ", Date: " + date +
                ", Session: " + session +
                ", Price: £" + price;
    }
}
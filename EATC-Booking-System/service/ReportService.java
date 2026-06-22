package service;

import model.*;

import java.util.List;

public class ReportService {

    public void generateLessonReport(
            List<Lesson> lessons,
            List<Review> reviews) {

        System.out.println("\n===== LESSON REPORT =====");

        for (Lesson lesson : lessons) {

            int studentCount = lesson.getBookings().size();

            double totalRating = 0;

            int reviewCount = 0;

            for (Review review : reviews) {

                if (review.getLesson().getLessonId() == lesson.getLessonId()) {

                    totalRating += review.getRating();

                    reviewCount++;
                }
            }

            double averageRating = 0;

            if (reviewCount > 0) {

                averageRating = totalRating/reviewCount;
            }

            System.out.println(
                    "Lesson ID: "
                            + lesson.getLessonId()
                            + " | Subject: "
                            + lesson.getSubject()
                            + " | Students: "
                            + studentCount
                            + " | Average Rating: "
                            + String.format("%.2f",
                            averageRating)+"\n------------------------------------------------");
        }
    }

    public void generateIncomeReport(List<Lesson> lessons) {

        Subject highestSubject = null;
        double highestIncome = 0;

        for (Subject subject : Subject.values()) {

            double income = 0;

            for (Lesson lesson : lessons) {

                if (lesson.getSubject() == subject) {

                    income += lesson.getPrice() * lesson.getBookings().size();
                }
            }

            if (income > highestIncome) {
                highestIncome = income;
                highestSubject = subject;
            }
        }

        System.out.println("\nHighest Income Subject: " + highestSubject );

        System.out.println("Income: £" + highestIncome );
    }
}
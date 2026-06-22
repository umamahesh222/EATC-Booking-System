package util;

import model.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DataInitializer {

    public static List<Student> createStudents() {

        List<Student> students = new ArrayList<>();

        students.add(new Student(1,"John Smith","Male",
                LocalDate.of(2012,1,10),
                "London","07111111111"));

        students.add(new Student(2,"Emma Brown","Female",
                LocalDate.of(2012,3,15),
                "London","07222222222"));

        students.add(new Student(3,"Oliver Jones","Male",
                LocalDate.of(2011,5,20),
                "Watford","07333333333"));

        students.add(new Student(4,"Sophia Taylor","Female",
                LocalDate.of(2012,7,5),
                "Watford","07444444444"));

        students.add(new Student(5,"James Wilson","Male",
                LocalDate.of(2011,9,11),
                "St Albans","07555555555"));

        students.add(new Student(6,"Isabella White","Female",
                LocalDate.of(2012,2,28),
                "St Albans","07666666666"));

        students.add(new Student(7,"Liam Harris","Male",
                LocalDate.of(2011,11,17),
                "Hemel","07777777777"));

        students.add(new Student(8,"Mia Martin","Female",
                LocalDate.of(2012,4,8),
                "Hemel","07888888888"));

        students.add(new Student(9,"Noah Thompson","Male",
                LocalDate.of(2011,6,30),
                "Hatfield","07999999999"));

        students.add(new Student(10,"Charlotte Clark","Female",
                LocalDate.of(2012,12,1),
                "Hatfield","07000000000"));

        return students;
    }

    public static List<Lesson> createLessons() {

        List<Lesson> lessons = new ArrayList<>();

        LocalDate startDate = LocalDate.of(2026, 1, 3);

        int lessonId = 1;

        for(int week = 0; week < 8; week++) {

            LocalDate saturday = startDate.plusWeeks(week);
            LocalDate sunday = saturday.plusDays(1);

            lessons.add(new Lesson(
                    lessonId++,
                    Subject.ENGLISH,
                    saturday,
                    "Morning",
                    25.0,
                    4));

            lessons.add(new Lesson(
                    lessonId++,
                    Subject.MATH,
                    saturday,
                    "Afternoon",
                    30.0,
                    4));

            lessons.add(new Lesson(
                    lessonId++,
                    Subject.VERBAL_REASONING,
                    sunday,
                    "Morning",
                    28.0,
                    4));

            lessons.add(new Lesson(
                    lessonId++,
                    Subject.NON_VERBAL_REASONING,
                    sunday,
                    "Afternoon",
                    28.0,
                    4));
        }

        return lessons;
    }
}
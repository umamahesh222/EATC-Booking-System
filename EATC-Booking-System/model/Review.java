package model;

public class Review {

    private Student student;
    private Lesson lesson;
    private int rating;
    private String comment;

    public Review(Student student, Lesson lesson,
                  int rating, String comment) {

        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException(
                    "Rating must be between 1 and 5"
            );
        }

        this.student = student;
        this.lesson = lesson;
        this.rating = rating;
        this.comment = comment;
    }

    public Student getStudent() {
        return student;
    }

    public Lesson getLesson() {
        return lesson;
    }

    public int getRating() {
        return rating;
    }

    public String getComment() {
        return comment;
    }
}
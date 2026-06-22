package model;

import java.time.LocalDate;

public class Student {

    private int studentId;
    private String name;
    private String gender;
    private LocalDate dob;
    private String address;
    private String emergencyContact;

    public Student(int studentId, String name, String gender,
                   LocalDate dob, String address,
                   String emergencyContact) {

        this.studentId = studentId;
        this.name = name;
        this.gender = gender;
        this.dob = dob;
        this.address = address;
        this.emergencyContact = emergencyContact;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public LocalDate getDob() {
        return dob;
    }

    public String getAddress() {
        return address;
    }

    public String getEmergencyContact() {
        return emergencyContact;
    }

    @Override
    public String toString() {
        return "Student ID: " + studentId +
                ", Name: " + name +
                ", Gender: " + gender;
    }
}
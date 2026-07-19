package school.management;

import java.util.ArrayList;
import student.management.exceptions.*;

/**
 * Manages all student records in the Student Management System.
 * Responsible for validation, CRUD operations, and automatic
 * student ID generation.
 *
 * @author Muhammad Mukhtar Jibril
 * @version 1.0
 */
public class StudentManager {

    /*---------------------------------------
     * Instance Variables
     *--------------------------------------*/

    /** Stores all registered students. */
    private ArrayList<Student> students;

    /** Used to generate unique student IDs. */
    private static int nextStudentNumber = 1;

    /*---------------------------------------
     * Constructor
     *--------------------------------------*/

    /**
     * Creates an empty StudentManager.
     */
    public StudentManager() {
        students = new ArrayList<>();
    }

    /*---------------------------------------
     * Private Helper Methods
     *--------------------------------------*/

    /**
     * Generates the next available student ID.
     *
     * @return a unique student ID
     */
    private String generateStudentID() {

        String studentID = String.format("ST%03d", nextStudentNumber);
        nextStudentNumber++;
        return studentID;

    }

    /*---------------------------------------
     * Validation Methods
     *--------------------------------------*/

    /**
     * Validates a student's full name.
     *
     * @param fullName the student's full name
     * @throws InvalidNameException if the name is invalid
     */
    public void validateFullName(String fullName)
            throws InvalidNameException {

        if (fullName == null || fullName.trim().isEmpty()) {

            throw new InvalidNameException(
                    "Full name is required. Please enter your name.");

        }

        if (fullName.matches(".*\\d.*")) {

            throw new InvalidNameException(
                    "Name cannot contain numbers. Please enter letters only.");

        }

    }

    /**
     * Validates a student's age.
     *
     * @param age the student's age
     * @throws InvalidAgeException if the age is outside the valid range
     */
    public void validateAge(int age)
            throws InvalidAgeException {

        if (age < 16 || age > 70) {

            throw new InvalidAgeException(
                    "Age must be between 16 and 70.");

        }

    }

    /**
     * Validates a student's gender.
     *
     * @param gender the student's gender
     * @throws InvalidGenderException if the gender is invalid
     */
    public void validateGender(String gender)
            throws InvalidGenderException {

        if (gender == null || gender.trim().isEmpty()) {

            throw new InvalidGenderException(
                    "Gender is required.");

        }

        if (!gender.equalsIgnoreCase("male")
                && !gender.equalsIgnoreCase("female")) {

            throw new InvalidGenderException(
                    "Kindly select Male or Female.");

        }

    }

    /**
     * Validates a student's department.
     *
     * @param department the student's department
     * @throws InvalidDepartmentException if the department is invalid
     */
    public void validateDepartment(String department)
            throws InvalidDepartmentException {

        if (department == null || department.trim().isEmpty()) {

            throw new InvalidDepartmentException(
                    "Kindly enter a department.");

        }

    }

    /**
     * Validates a student's GPA.
     *
     * @param gpa the student's GPA
     * @throws InvalidGPAException if the GPA is invalid
     */
    public void validateGPA(double gpa)
            throws InvalidGPAException {

        if (gpa < 0.00 || gpa > 4.00) {

            throw new InvalidGPAException(
                    "GPA must be between 0.00 and 4.00.");

        }

    }

    /*---------------------------------------
     * CRUD Operations
     *--------------------------------------*/

    /**
     * Adds a new student to the system.
     *
     * @param fullName the student's full name
     * @param age the student's age
     * @param gender the student's gender
     * @param department the student's department
     * @param gpa the student's GPA
     * @return the newly created Student object
     * @throws InvalidNameException if the name is invalid
     * @throws InvalidAgeException if the age is invalid
     * @throws InvalidGenderException if the gender is invalid
     * @throws InvalidDepartmentException if the department is invalid
     * @throws InvalidGPAException if the GPA is invalid
     */
    public Student addStudent(String fullName,
                              int age,
                              String gender,
                              String department,
                              double gpa)
            throws InvalidNameException,
            InvalidAgeException,
            InvalidGenderException,
            InvalidDepartmentException,
            InvalidGPAException {

        validateFullName(fullName);
        validateAge(age);
        validateGender(gender);
        validateDepartment(department);
        validateGPA(gpa);

        Student newStudent = new Student(
                generateStudentID(),
                fullName,
                age,
                gender,
                department,
                gpa);

        students.add(newStudent);

        return newStudent;
    }

    /**
     * Searches for a student using the student ID.
     *
     * @param studentID the student ID
     * @return the matching Student object, or null if not found
     */
    public Student searchStudent(String studentID) {

        for (Student student : students) {

            if (student.getStudentID().equalsIgnoreCase(studentID)) {

                return student;

            }

        }

        return null;
    }

    /**
     * Returns a copy of all registered students.
     *
     * @return a copy of the student list
     */
    public ArrayList<Student> getAllStudents() {

        return new ArrayList<>(students);

    }

    /**
     * Updates an existing student's information.
     *
     * @param studentID the student ID
     * @param fullName the new full name
     * @param age the new age
     * @param gender the new gender
     * @param department the new department
     * @param gpa the new GPA
     * @return true if updated successfully; otherwise false
     * @throws InvalidNameException if the name is invalid
     * @throws InvalidAgeException if the age is invalid
     * @throws InvalidGenderException if the gender is invalid
     * @throws InvalidDepartmentException if the department is invalid
     * @throws InvalidGPAException if the GPA is invalid
     */
    public boolean updateStudent(String studentID,
                                 String fullName,
                                 int age,
                                 String gender,
                                 String department,
                                 double gpa)
            throws InvalidNameException,
            InvalidAgeException,
            InvalidGenderException,
            InvalidDepartmentException,
            InvalidGPAException {

        Student student = searchStudent(studentID);

        if (student == null) {
            return false;
        }

        validateFullName(fullName);
        validateAge(age);
        validateGender(gender);
        validateDepartment(department);
        validateGPA(gpa);

        student.setFullName(fullName);
        student.setAge(age);
        student.setGender(gender);
        student.setDepartment(department);
        student.setGPA(gpa);

        return true;
    }

    /**
     * Deletes a student from the system.
     *
     * @param studentID the student ID
     * @return true if deleted successfully; otherwise false
     */
    public boolean deleteStudent(String studentID) {

        Student student = searchStudent(studentID);

        if (student == null) {
            return false;
        }

        students.remove(student);

        return true;
    }

}
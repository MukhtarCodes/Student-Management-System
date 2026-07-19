package school.management;

/**
 * Represents a student in the Student Management System.
 * Stores the student's unique ID, personal information,
 * department, and Grade Point Average (GPA).
 *
 * @author Muhammad Mukhtar Jibril
 * @version 1.0
 */
public class Student {

    /*---------------------------------------
     * Instance Variables
     *--------------------------------------*/

    /** The student's unique ID. */
    private String studentID;

    /** The student's full name. */
    private String fullName;

    /** The student's age. */
    private int age;

    /** The student's gender. */
    private String gender;

    /** The student's department. */
    private String department;

    /** The student's Grade Point Average. */
    private double gpa;

    /*---------------------------------------
     * Constructor
     *--------------------------------------*/

    /**
     * Creates a new Student object.
     *
     * @param studentID  the student's unique ID
     * @param fullName   the student's full name
     * @param age        the student's age
     * @param gender     the student's gender
     * @param department the student's department
     * @param gpa        the student's GPA
     */
    public Student(String studentID,
                   String fullName,
                   int age,
                   String gender,
                   String department,
                   double gpa) {

        this.studentID = studentID;
        this.fullName = fullName;
        this.age = age;
        this.gender = gender;
        this.department = department;
        this.gpa = gpa;
    }

    /*---------------------------------------
     * Getters
     *--------------------------------------*/

    /**
     * Returns the student's unique ID.
     *
     * @return the student ID
     */
    public String getStudentID() {
        return studentID;
    }

    /**
     * Returns the student's full name.
     *
     * @return the student's full name
     */
    public String getFullName() {
        return fullName;
    }

    /**
     * Returns the student's age.
     *
     * @return the student's age
     */
    public int getAge() {
        return age;
    }

    /**
     * Returns the student's gender.
     *
     * @return the student's gender
     */
    public String getGender() {
        return gender;
    }

    /**
     * Returns the student's department.
     *
     * @return the student's department
     */
    public String getDepartment() {
        return department;
    }

    /**
     * Returns the student's Grade Point Average.
     *
     * @return the student's GPA
     */
    public double getGPA() {
        return gpa;
    }

    /*---------------------------------------
     * Setters
     *--------------------------------------*/

    /**
     * Updates the student's full name.
     *
     * @param fullName the new full name
     */
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    /**
     * Updates the student's age.
     *
     * @param age the new age
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * Updates the student's gender.
     *
     * @param gender the new gender
     */
    public void setGender(String gender) {
        this.gender = gender;
    }

    /**
     * Updates the student's department.
     *
     * @param department the new department
     */
    public void setDepartment(String department) {
        this.department = department;
    }

    /**
     * Updates the student's Grade Point Average.
     *
     * @param gpa the new GPA
     */
    public void setGPA(double gpa) {
        this.gpa = gpa;
    }

    /*---------------------------------------
     * Object Methods
     *--------------------------------------*/

    /**
     * Returns a formatted string representation
     * of the student's information.
     *
     * @return the formatted student details
     */
    @Override
    public String toString() {

        return "----------------------------------------"
                + "\nStudent ID : " + studentID
                + "\nName       : " + fullName
                + "\nAge        : " + age
                + "\nGender     : " + gender
                + "\nDepartment : " + department
                + "\nGPA        : " + String.format("%.2f", gpa)
                + "\n----------------------------------------";
    }
}
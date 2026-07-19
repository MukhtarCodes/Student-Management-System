package school.management;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

import student.management.exceptions.*;

/**
 * Entry point for the Student Management System.
 * Handles user interaction through a menu-driven console interface.
 *
 * @author Muhammad Mukhtar Jibril
 * @version 1.0
 */
public class Main {

	/*---------------------------------------
	 * Instance Variables
	 *--------------------------------------*/

	/** Manages all student operations. */
	private static final StudentManager studentManager = new StudentManager();

	/** Reads user input from the keyboard. */
	private static final Scanner input = new Scanner(System.in);

	/** Stores the user's menu choice. */
	private static int choice;

	/** Total number of menu options. */
	private static final int MENU_OPTIONS = 6;

	/*---------------------------------------
	 * Main Method
	 *--------------------------------------*/

	/**
	 * Starts the Student Management System.
	 *
	 * @param args command-line arguments
	 */
	public static void main(String[] args) {

		startProgram();

	}

	/*---------------------------------------
	 * Program Control Methods
	 *--------------------------------------*/

	/**
	 * Runs the main menu until the user chooses to exit.
	 */
	private static void startProgram() {

		boolean running = true;

		while (running) {

			studentMenu();

			System.out.print("Select an option: ");

			try {

				choice = input.nextInt();
				input.nextLine();

				if (choice < 1 || choice > MENU_OPTIONS) {

					throw new IllegalArgumentException(
						"\nPlease choose a number between 1 and "
						+ MENU_OPTIONS + ".");

				}

			}

			catch (InputMismatchException e) {

				System.out.println("\nPlease enter a valid number.");
				input.nextLine();
				continue;

			}

			catch (IllegalArgumentException e) {

				System.out.println(e.getMessage());
				continue;

			}

			switch (choice) {

			case 1:
				addStudent();
				break;

			case 2:
				searchStudent();
				break;

			case 3:
				viewAllStudent();
				break;

			case 4:
				updateStudent();
				break;

			case 5:
				deleteStudent();
				break;

			case MENU_OPTIONS:

				System.out.println(
					"\nThank you for using the Student Management System.");

				running = false;
				break;

			default:

				System.out.println(
					"\nUnexpected error. Please try again.");

			}

		}

		input.close();

	}



	/**
	* Displays the application's main menu.
	*/
	private static void studentMenu() {

		printHeader("Student Management System");

		String[] menu = {
			"Add Student",
			"Search Student",
			"View All Students",
			"Update Student",
			"Delete Student",
			"Exit"
		};

		for (int i = 0; i < menu.length; i++) {

			System.out.println((i + 1) + ". " + menu[i]);

		}

		System.out.println();

	}

	/*---------------------------------------
	 * Display Helper Methods
	 *--------------------------------------*/

	/**
	 * Displays a formatted section header.
	 *
	 * @param title the header title
	 */
	private static void printHeader(String title) {

		System.out.println("\n========== "
						   + title.toUpperCase()
						   + " ==========\n");

	}

	/**
	 * Displays a separator line.
	 */
	private static void printSeparator() {

		System.out.println("----------------------------------------");

	}

	/**
	 * Displays a student's information in a consistent format.
	 *
	 * @param student the student to display
	 */
	private static void displayStudent(Student student) {

		printSeparator();
		System.out.print(student);
		printSeparator();

	}

	/**
	 * Collects student information, validates each field,
	 * and adds the student to the system.
	 */
	private static void addStudent() {

		String fullName;
		int age;
		String gender;
		String department;
		double gpa;

		/*------------------------------
		 * Full Name
		 *-----------------------------*/
		while (true) {

			System.out.print("\nEnter Student's Full Name: ");
			fullName = input.nextLine().trim();

			try {

				studentManager.validateFullName(fullName);
				break;

			}

			catch (InvalidNameException e) {

				System.out.println(e.getMessage());

			}

		}

		/*------------------------------
		 * Age
		 *-----------------------------*/
		while (true) {

			try {

				System.out.print("\nEnter Student's Age: ");
				age = input.nextInt();
				input.nextLine();

				studentManager.validateAge(age);
				break;

			}

			catch (InputMismatchException e) {

				System.out.println("Age must be a whole number.");
				input.nextLine();

			}

			catch (InvalidAgeException e) {

				System.out.println(e.getMessage());

			}

		}

		/*------------------------------
		 * Gender
		 *-----------------------------*/
		while (true) {

			System.out.print("\nEnter Student's Gender: ");
			gender = input.nextLine().trim();

			try {

				studentManager.validateGender(gender);
				break;

			}

			catch (InvalidGenderException e) {

				System.out.println(e.getMessage());

			}

		}

		/*------------------------------
		 * Department
		 *-----------------------------*/
		while (true) {

			System.out.print("\nEnter Student's Department: ");
			department = input.nextLine().trim();

			try {

				studentManager.validateDepartment(department);
				break;

			}

			catch (InvalidDepartmentException e) {

				System.out.println(e.getMessage());

			}

		}



		/*------------------------------
		* GPA
		*-----------------------------*/
		while (true) {

			try {

				System.out.print("\nAssign GPA: ");
				gpa = input.nextDouble();
				input.nextLine();

				studentManager.validateGPA(gpa);
				break;

			}

			catch (InputMismatchException e) {

				System.out.println("GPA must be a valid decimal number.");
				input.nextLine();

			}

			catch (InvalidGPAException e) {

				System.out.println(e.getMessage());

			}

		}

		try {

			Student newStudent = studentManager.addStudent(
									 fullName,
									 age,
									 gender,
									 department,
									 gpa
								 );

			System.out.println("\nStudent added successfully!");

			printHeader("Student Details");
			displayStudent(newStudent);

		}

		catch (InvalidNameException
					| InvalidAgeException
					| InvalidGenderException
					| InvalidDepartmentException
					| InvalidGPAException e) {

			System.out.println(e.getMessage());

		}

	}

	/**
	 * Searches for a student using the student ID
	 * and displays the student's information.
	 */
	private static void searchStudent() {

		System.out.print("\nEnter Student ID: ");
		String studentID = input.nextLine().trim();

		Student foundStudent = studentManager.searchStudent(studentID);

		if (foundStudent == null) {

			System.out.println("\nNo student found with ID " + studentID + ".");

		}

		else {

			printHeader("Student Details");
			displayStudent(foundStudent);

		}

	}

	/**
	 * Displays all registered students.
	 */
	private static void viewAllStudent() {

		ArrayList<Student> students = studentManager.getAllStudents();

		if (students.isEmpty()) {

			System.out.println("\nNo students have been registered yet.");
			return;

		}

		printHeader("Registered Students");

		for (Student student : students) {

			displayStudent(student);

		}

	}



	/**
	* Updates an existing student's information.
	*/
	private static void updateStudent() {

		System.out.print("\nEnter Student ID: ");
		String studentID = input.nextLine().trim();

		Student foundStudent = studentManager.searchStudent(studentID);

		if (foundStudent == null) {

			System.out.println("\nNo student found with ID " + studentID + ".");
			return;

		}

		printHeader("Current Student Information");
		displayStudent(foundStudent);

		String fullName;
		int age;
		String gender;
		String department;
		double gpa;

		while (true) {

			System.out.print("\nEnter New Full Name: ");
			fullName = input.nextLine().trim();

			try {

				studentManager.validateFullName(fullName);
				break;

			}

			catch (InvalidNameException e) {

				System.out.println(e.getMessage());

			}

		}

		while (true) {

			try {

				System.out.print("\nEnter New Age: ");
				age = input.nextInt();
				input.nextLine();

				studentManager.validateAge(age);
				break;

			}

			catch (InputMismatchException e) {

				System.out.println("Age must be a whole number.");
				input.nextLine();

			}

			catch (InvalidAgeException e) {

				System.out.println(e.getMessage());

			}

		}

		while (true) {

			System.out.print("\nEnter New Gender: ");
			gender = input.nextLine().trim();

			try {

				studentManager.validateGender(gender);
				break;

			}

			catch (InvalidGenderException e) {

				System.out.println(e.getMessage());

			}

		}

		while (true) {

			System.out.print("\nEnter New Department: ");
			department = input.nextLine().trim();

			try {

				studentManager.validateDepartment(department);
				break;

			}

			catch (InvalidDepartmentException e) {

				System.out.println(e.getMessage());

			}

		}

		while (true) {

			try {

				System.out.print("\nEnter New GPA: ");
				gpa = input.nextDouble();
				input.nextLine();

				studentManager.validateGPA(gpa);
				break;

			}

			catch (InputMismatchException e) {

				System.out.println("GPA must be a valid decimal number.");
				input.nextLine();

			}

			catch (InvalidGPAException e) {

				System.out.println(e.getMessage());

			}

		}

		try {

			boolean updated = studentManager.updateStudent(
								  studentID,
								  fullName,
								  age,
								  gender,
								  department,
								  gpa);

			if (updated) {

				System.out.println("\nStudent updated successfully!");

				printHeader("Updated Student Information");
				displayStudent(studentManager.searchStudent(studentID));

			}

		}

		catch (InvalidNameException
					| InvalidAgeException
					| InvalidGenderException
					| InvalidDepartmentException
					| InvalidGPAException e) {

			System.out.println(e.getMessage());

		}

	}

	/**
	 * Deletes a student from the system.
	 */
	private static void deleteStudent() {

		System.out.print("\nEnter Student ID: ");
		String studentID = input.nextLine().trim();

		Student foundStudent = studentManager.searchStudent(studentID);

		if (foundStudent == null) {

			System.out.println("\nNo student found with ID " + studentID + ".");
			return;

		}

		printHeader("Student To Be Deleted");
		displayStudent(foundStudent);

		String confirmation;

		while (true) {

			System.out.print("\nAre you sure? (Yes/No): ");
			confirmation = input.nextLine().trim();

			if (confirmation.equalsIgnoreCase("Yes")) {

				break;

			}

			if (confirmation.equalsIgnoreCase("No")) {

				System.out.println("\nDeletion cancelled.");
				return;

			}

			System.out.println("Please enter Yes or No.");

		}

		boolean deleted = studentManager.deleteStudent(studentID);

		if (deleted) {

			System.out.println("\nStudent deleted successfully!");

		}

	}



package studentdatabaseapp;

import java.util.Scanner;

public class StudentDatabaseApp {
	public static void main(String[] args) {

		System.out.print("Enter number of new students to enroll: ");
		Scanner in = new Scanner(System.in);
		int numOfStudents = in.nextInt();
		Student[] students = new Student[numOfStudents];

		// Create n number of new students
		for (int n = 0; n < numOfStudents; n++) {
			students[n] = new Student();
			students[n].enroll();
			students[n].viewBalance();
			students[n].payTuition();
			students[n].showInfo();
		}

		for (int n = 0; n < numOfStudents; n++) {
			System.out.println("\nSTUDENT " + (n + 1) + " INFORMATION:");
			System.out.println(students[n].showInfo());
		}

	}

}

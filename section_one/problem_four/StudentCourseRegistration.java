package hackathon_round_bank_set.section_one.problem_four;

import java.util.ArrayList;
import java.util.Comparator;

public class StudentCourseRegistration {

	public static void main(String[] args) {

		ArrayList<Course> courses = new ArrayList<>();

		courses.add(new Course(101, "Java", 6, 15000));
		courses.add(new Course(102, "Python", 4, 12000));
		courses.add(new Course(103, "Web Development", 3, 10000));
		courses.add(new Course(104, "Data Science", 8, 25000));
		courses.add(new Course(105, "Sql", 2, 8000));

		System.out.println("----------- All Courses ------------");
		for (Course course : courses) {
			course.display();
		}
		// Updating course
		System.out.println("\n----- Updating Course -----");

		for (Course course : courses) {
			if (course.getCourseId() == 102) {
				course.setCourseName("Advanced Python");
				course.setDuration(5);
				course.setFees(14000);
			}
		}

		System.out.println("Course updated successfully.");

		// Removing course
		System.out.println("\n----- Removing Course -----");

		courses.removeIf(course -> course.getCourseId() == 105);

		System.out.println("Course removed successfully.");

		// Searching course by ID
		System.out.println("\n----- Searching Course by ID -----");

		for (Course course : courses) {
			if (course.getCourseId() == 101) {
				course.display();
			}
		}

		// Searching course by name
		System.out.println("\n----- Searching Course by Name -----");

		for (Course course : courses) {
			if (course.getCourseName().equalsIgnoreCase("Java")) {
				course.display();
			}
		}

		// Sorting courses by duration
		System.out.println("\n----- Courses Sorted by Duration -----");

		courses.sort(Comparator.comparingInt(course -> course.getDuration()));

		for (Course c : courses) {
			c.display();
		}

		// Display courses within fee range
		System.out.println("\n----- Courses Within Fee Range -----");

		double minFees = 10000;
		double maxFees = 20000;

		for (Course course : courses) {
			if (course.getFees() >= minFees && course.getFees() <= maxFees) {
				course.display();
			}
		}
	}

}

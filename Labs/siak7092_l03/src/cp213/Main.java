package cp213;

import java.time.LocalDate;

/**
 * Tests the Student class.
 *
 * @author Mwilu Siakachoma
 * @version 2025-10-04
 */
public class Main {

    public static void main(String[] args) {
	final String line = "-".repeat(40);
	int id = 123456;
	String surname = "Brown";
	String forename = "David";
	LocalDate birthDate = LocalDate.parse("1962-10-25");
	Student student = new Student(id, surname, forename, birthDate);
	System.out.println("New Student:");
	System.out.println(student);
	System.out.println(line);
	System.out.println("Test Getters");
	System.out.println("Forename: " + student.getForename());
	System.out.println("Surname: " + student.getSurname());
	System.out.println("ID: " + student.getId());
	System.out.println("Birthdate: " + student.getBirthDate());

	// call getters here

	System.out.println(line);

	// call setters here
	System.out.println("Test Setters");
	System.out.println("Updated Student:");
	Student std = new Student(143247, "Greg", "David", LocalDate.of(2005, 02, 7));
	std.setId(999999);
	std.setSurname("Jim");
	std.setForename("Bob");
	std.setBirthDate(LocalDate.of(2022, 10, 25));
	System.out.println(std);
	System.out.println(line);
	System.out.println("Test compareTo");

	// create new Students - call comparisons here
	Student student2 = new Student(143247, "Greg", "David", LocalDate.of(2005, 02, 7));
	Student student3 = new Student(143247, "Brown", "Sammie", LocalDate.of(1962, 10, 25));
	Student student4 = new Student(123456, "Brown", "David", LocalDate.of(1962, 10, 25));
	System.out.println("Compare student 1 to student 2: " + student.compareTo(student2));
	System.out.println("Compare student 2 to student 3: " + student2.compareTo(student3));
	System.out.println("Compare student 3 to student 1: " + student.compareTo(student));
	System.out.println("Compare student 4 to student 1: " + student4.compareTo(student));
    }

}

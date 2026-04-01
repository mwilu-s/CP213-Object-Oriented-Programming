package cp213;

import java.time.LocalDate;

/**
 * Student class definition.
 *
 * @author Mwilu Siakachoma 169107092
 * @version 2025-10-04
 */
public class Student implements Comparable<Student> {

    // Attributes
    private LocalDate birthDate = null;
    private String forename = "";
    private int id = 0;
    private String surname = "";

    /**
     * Instantiates a Student object.
     *
     * @param id        student ID number
     * @param surname   student surname
     * @param forename  name of forename
     * @param birthDate birthDate in 'YYYY-MM-DD' format
     */
    public Student(int id, String surname, String forename, LocalDate birthDate) {

	// assign attributes here
	this.birthDate = birthDate;
	this.forename = forename;
	this.id = id;
	this.surname = surname;

    }

    /*
     * (non-Javadoc)
     *
     * @see java.lang.Object#toString() Creates a formatted string of student data.
     */
    @Override
    public String toString() {
	String string = "";

	// your code here
	string = "Name:      " + forename + ", " + surname + "\nID:        " + id + "\nBirthdate: " + birthDate;

	return string;
    }

    /*
     * (non-Javadoc)
     *
     * @see java.lang.Comparable#compareTo(java.lang.Object)
     */
    @Override
    public int compareTo(final Student target) {
	int result = 0;

	if (result == 0) {
	    result = this.forename.compareTo(target.forename);
	}

	if (result == 0) {
	    result = Integer.compare(this.id, target.id);
	}

	// your code here

	return result;
    }

    // getters and setters defined here

    /**
     * Gets the student's id number.
     * 
     * @return the student's id.
     */
    public int getId() {
	return id;
    }

    /**
     * Gets the student's surname.
     * 
     * @return the student's surname.
     */
    public String getSurname() {
	return surname;
    }

    /**
     * Gets the student's first name.
     * 
     * @return the student's forename.
     */
    public String getForename() {
	return forename;
    }

    /**
     * Gets the student's birthday.
     * 
     * @return the student's birthday.
     */
    public LocalDate getBirthDate() {
	return birthDate;
    }

    /**
     * Modifies the student's current id to a new one.
     * 
     * @param newID the new id to update the current one.
     */
    public void setId(int newID) {
	id = newID;
    }

    /**
     * Modifies the student's surname to a new one.
     * 
     * @param newSurname the new surname to update the current one.
     */
    public void setSurname(String newSurname) {
	surname = newSurname;
    }

    /**
     * Modifies the student's name to a new one.
     * 
     * @param newForename the new first name to update the current one.
     */
    public void setForename(String newForename) {
	forename = newForename;
    }

    /**
     * Modifies the student's date of birth.
     * 
     * @param newBirthDate the new date of birth to update the current one.
     */
    public void setBirthDate(LocalDate newBirthDate) {
	birthDate = newBirthDate;
    }

}

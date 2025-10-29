package HotelReservations;

import java.time.*;

public class Person {

	private String firstName;
	private String lastName;
	private Gender gender;
	private Address address;
	private LocalDate birthDate;

	// constructor, validated
	public Person(String f, String l, Gender gender, Address add, String birthDateStr) {
		if (f != null)
			this.firstName = f;
		if (l != null)
			this.lastName = l;
		if (gender != null)
			this.gender = gender;
		if (add != null)
			this.address = add;
		if (birthDateStr != null) {
			this.birthDate = LocalDate.parse(birthDateStr); // convert from LocalDate to String
		}
	}

	// constructor, validated
	public Person(String f, String l, Gender gender, Address add, LocalDate birthDateStr) {
		if (f != null)
			this.firstName = f;
		if (l != null)
			this.lastName = l;
		if (gender != null)
			this.gender = gender;
		if (add != null)
			this.address = add;
		if (birthDate != null) {
			this.birthDate = birthDateStr;
		}
	}

//constructor
	public Person(String f, String l, Gender gender, String street, String city, String state, String zip,
			String birthDateStr) {
		if (f != null)
			this.firstName = f;
		if (l != null)
			this.lastName = l;
		if (gender != null)
			this.gender = gender;
		if (street != null && city != null && state != null && zip != null)
			this.address = new Address(street, city, state, zip);

		if (birthDateStr != null)
			this.birthDate = LocalDate.parse(birthDateStr);
	}

	// copy constructor
	public Person(Person p) {
		this(p.firstName, p.lastName, p.gender, p.address, p.birthDate);
	}

	// method to getFirstName
	public String getFirstName() {
		return firstName;
	}

	// method to getLastName
	public String getLastName() {
		return lastName;
	}

	// method to getGender
	public Gender getGender() {
		return gender;
	}

	// method to getBirthDate
	public LocalDate getBirthDate() {
		return birthDate;
	}

	// method to getAddress
	public Address getAddress() {
		return address;
	}

	// method to setLastName
	public void setLastName(String last) {
		if (last != null)
			this.lastName = last;
	}

	// method to setAddress
	public void setAddress(Address addr) {
		if (addr != null)
			this.address = addr;
	}

	// toString method
	@Override
	public String toString() {
		StringBuilder str = new StringBuilder();
		str.append("\nFirst name: " + firstName);
		str.append("\nLast name: " + lastName);
		str.append("\nGender: " + gender);
		str.append(address);
		str.append("\nBirthday: " + birthDate);
		return str.toString();
	}

	// equals method
	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null)
			return false;
		if (this.getClass() != o.getClass())
			return false;
		Person other = (Person) o;

		// compare first name
		if (this.firstName == null) {
			if (other.firstName != null)
				return false;
		} else if (!(this.firstName.equals(other.firstName)))
			return false;

		// compare last name
		if (this.lastName == null) {
			if (other.lastName != null)
				return false;
		} else if (!(this.lastName.equals(other.lastName)))
			return false;

	
		// compare birthdate
		if (this.birthDate == null) {
			if (other.birthDate != null)
				return false;
		} else if (!(this.birthDate.equals(other.birthDate)))
			return false;

		return true;
	}
}

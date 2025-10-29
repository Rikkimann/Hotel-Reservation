package HotelReservations;

public class Guest extends Person {
	private String reservationNumber;
	private String phoneNumber;
	private String email;

	
//constructor
//DIDNT VALIDATE!!!!!!!!!!!!!!!!!!!!
	public Guest(String firstName, String lastName, Gender gender, Address address, String birthdate,
			String reservationNumber, String phoneNumber, String email) {
		super(firstName, lastName, gender, address, birthdate);
		this.reservationNumber = reservationNumber;
		this.phoneNumber = phoneNumber;
		this.email = email;
	}

	// copy constructor
	public Guest(Guest g) {
		super(g.getFirstName(), g.getLastName(), g.getGender(), g.getAddress(), g.getBirthDate());
		this.reservationNumber = g.reservationNumber;
		this.phoneNumber = g.phoneNumber;
		this.email = g.email;

	}
	//overloaded constructor
		public Guest() {
			super(null,null,null,null,(String)null);
			this.reservationNumber=null;
			this.phoneNumber=null;
			this.email=null;
		}
	// method to setRerservationNumber, validated
	public void setReservationNumber(String reservationNumber) {
		if (reservationNumber != null)
			this.reservationNumber = reservationNumber;
	}

	// method to setPhoneNumber, validated
	public void setPhoneNumber(String phoneNumber) {
		if (phoneNumber != null)
			this.phoneNumber = phoneNumber;
	}

	// method to setEmail, validated
	public void setEmail(String email) {
		if (email != null)
			this.email = email;
	}

	// method to getReservationNumber
	public String getReservationNumber() {
		return reservationNumber;
	}

	// method to getPhoneNumber
	public String getPhoneNumber() {
		return phoneNumber;
	}

	// method to getEmail
	public String getEmail() {
		return email;
	}

	@Override
	// toString method
	public String toString() {
		StringBuilder str = new StringBuilder();
		str.append(super.toString());
		str.append("\nYour reservation Number is: " + reservationNumber);
		str.append("\nYour phone Number is: " + phoneNumber);
		str.append("\nYour email is: " + email);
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
		Guest other = (Guest) o; // cast o to other

		if (this.reservationNumber == null) {
			if (other.reservationNumber != null)
				return false;
		}

		else if (!(this.reservationNumber.equals(other.reservationNumber)))
			return false;



		return true;
	}
}

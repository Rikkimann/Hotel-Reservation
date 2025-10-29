package HotelReservations;

public class Address {

	private String street;
	private String city;
	private String state;
	private String zipCode;

	// constructor with validators

	public Address(String street, String city, String state, String zip) {
		if (street != null)
			this.street = street;

		if (city != null)
			this.city = city;

		if (state != null)
			this.state = state;

		if (zip != null)
			this.zipCode = zip;
	}

	// getStreet method
	public String getStreet() {
		return street;
	}

	// getCity method
	public String getCity() {
		return city;
	}

	// getState method
	public String getState() {
		return state;
	}

	// getZip method
	public String getZip() {
		return zipCode;
	}

	public String toString() {
		StringBuilder str = new StringBuilder();
		str.append("\nAddress: \n");
		str.append("Street: "+ street + "\nCity: " + city + "\nState: " + state + "\nZipCode: " + zipCode );

		return str.toString();
	}
}

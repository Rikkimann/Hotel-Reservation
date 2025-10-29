package HotelReservations;



public class Room {

	private int roomNumber;
	private String roomType;
	private Boolean isAvailable;
	private double nightlyRate;

	public Room(int roomNumber, String roomType, Boolean isAvailable, double nightlyRate) {
		// GO BACK TO SEE IN THE CLIENT CODE HOW I INITIALIZED IT
		if (roomNumber != 0)
			this.roomNumber = roomNumber;
		if (roomType != null)
			this.roomType = roomType;
		if (isAvailable != null)
			this.isAvailable = isAvailable;
		try {
			if (nightlyRate > 0)
				this.nightlyRate = nightlyRate;
		} catch (InvalidRateException e) {
			System.out.println(e.getMessage());
		}
	}

	// overloaded constructor
	public Room() {
		;
	}

	/** setters */
	public void setRommNumber(int roomNumber) {
		this.roomNumber = roomNumber;
	}

	public void setRoomType(String roomType) {
		this.roomType = roomType;
	}

	public void setIsAvailble(Boolean isAvailable) {
		this.isAvailable = isAvailable;

	}

	public void setNightlyRate(double NightlyRate) {
		this.nightlyRate = NightlyRate;
	}

	/** getters */
	public int getRoomNumber() {
		return this.roomNumber;
	}

	public String getRommType() {
		return this.roomType;
	}

	public Boolean getIsAvailable() {
		return this.isAvailable;
	}

	public double getNightlyRate() {
		return this.nightlyRate;
	}

	public String toString() {
		StringBuilder str = new StringBuilder();
		str.append("Your room number is:" + roomNumber);
		str.append("\nYour room type is:" + roomType);
		str.append("\nYour nightly rate is:" + nightlyRate);
		return str.toString();
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (this.getClass() != obj.getClass())
			return false;

		Room other = (Room) obj; // cast obj to other
		if (this.roomNumber != other.roomNumber)// check to see if the room numbers are equal
			return false;
		return true;
	}

}

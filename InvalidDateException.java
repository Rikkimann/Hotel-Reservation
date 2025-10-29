package HotelReservations;

public class InvalidDateException extends RuntimeException {
	public InvalidDateException() {
		super("That is a invalid date");
	}

	public InvalidDateException(String message) {
		super(message);

	}
}

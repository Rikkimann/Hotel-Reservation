package HotelReservations;

public class InvalidRateException extends RuntimeException {

	public InvalidRateException() {
		super("That is a invalid nightly rate");
	}

	public InvalidRateException(String message) {
		super(message);

	}
}

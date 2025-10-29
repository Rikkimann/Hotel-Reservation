package HotelReservations;

public class EmployeeExistsException extends RuntimeException {
	public EmployeeExistsException() {
		super("That employee is already registered");
	}

	public EmployeeExistsException(String message) {
		super(message);

	}
}

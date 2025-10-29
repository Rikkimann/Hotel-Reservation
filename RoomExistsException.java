package HotelReservations;

public class RoomExistsException extends RuntimeException {
	public RoomExistsException() {
		super("That room is already taken");
	}

	public RoomExistsException(String message) {
		super(message);

	}
}

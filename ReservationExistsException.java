package HotelReservations;

public class ReservationExistsException  extends RuntimeException {
	
		public ReservationExistsException() {
			super("That reservation is already taken");
		}

		public ReservationExistsException(String message) {
			super(message);

		}
	}



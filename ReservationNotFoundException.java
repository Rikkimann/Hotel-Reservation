package HotelReservations;

public class ReservationNotFoundException extends RuntimeException {

		public ReservationNotFoundException() {
			super("That reservation doesd noe exist");
		}

		public ReservationNotFoundException(String message) {
			super(message);

		}
	
}

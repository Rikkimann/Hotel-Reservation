package HotelReservations;

import java.time.*;

public class Reservation {
	Room room;
	Guest guest;
	BookingStatus bookingStatus;
	LocalDate checkInDate;
	LocalDate checkOutDate;

	public Reservation() {
		;
	}

	public Reservation(Room room, Guest guest, BookingStatus bookingStatus, LocalDate checkInDate,
			LocalDate checkOutDate) {
		if(!checkInDate.isBefore(checkOutDate)) {
			throw new InvalidDateException("Check in date must be before check out date.");
		}
		this.room = room;
		this.guest = guest;
		this.bookingStatus = bookingStatus;
		this.checkInDate = checkInDate;
		this.checkOutDate = checkOutDate;
	}
	

//validate that the check out date is after the check in date
	public  Reservation(LocalDate checkInDate, LocalDate checkOutDate) {
		try {
			if (checkOutDate.isBefore(checkInDate))
this.checkInDate=checkInDate;
this.checkOutDate=checkOutDate;
				;
		} catch (InvalidDateException e) {
			System.out.println(e.getMessage());
		}
	}
	

//setters
	public void setRoom(Room room) {
		this.room = room;
	}

	public void setGuest(Guest guest) {
		this.guest = guest;
	}

	public void setBookingStatus(BookingStatus bookingStatus) {
		this.bookingStatus = bookingStatus;
	}

	public void setCheckInDate(LocalDate checkInDate) {
		this.checkInDate = checkInDate;
	}

	public void setCheckOutDate(LocalDate checkOutDate) {
		this.checkOutDate = checkOutDate;
	}

//getters
	public Room getRoom() {
		return room;
	}

	public Guest getGuest() {
		return guest;
	}

	public BookingStatus getBookingStatus() {
		return bookingStatus;
	}

	public LocalDate getCheckInDate() {
		return checkInDate;
	}

	public LocalDate getCheckOutDate() {
		return checkOutDate;
	}

	@Override
	public String toString() {
		StringBuilder str = new StringBuilder();
		str.append(room);// implicit call to the Room class toString
		str.append(guest); // implicit call to the Guest class toString
		str.append("\nYour booking status is:" + bookingStatus);
		str.append("\nYour check in date is:" + checkInDate);
		str.append("\nYour check out date is:" + checkOutDate);
		return str.toString();
	}
}

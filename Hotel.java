package HotelReservations;

import java.util.ArrayList;

public class Hotel {

	ArrayList<Room> rooms = new ArrayList<>();
	ArrayList<Reservation> reservations = new ArrayList<>();
	ArrayList<Employee> employees = new ArrayList<>();

	// no arg constructor in instantiate the ArrayLists;
	public Hotel() {
		rooms = new ArrayList<>();
		reservations = new ArrayList<>();
		employees = new ArrayList<>();
	}

	public Hotel(ArrayList<Room> rooms, ArrayList<Reservation> reservations, ArrayList<Employee> employees) {
		if (rooms != null)
			this.rooms = rooms;
		if (reservations != null)
			this.reservations = reservations;
		if (employees != null)
			this.employees = employees;

	}

	// deep copy constructor
	public Hotel(Hotel other) {
		this.rooms = new ArrayList<>(other.rooms);
		this.reservations = new ArrayList<>(other.reservations);
		this.employees = new ArrayList<>(other.employees);
	}

	// setters with deep copies
	public void setRooms(ArrayList<Room> rooms) {
		this.rooms = new ArrayList<Room>(rooms);
	}

	public void setReservations(ArrayList<Reservation> reservations) {
		this.reservations = new ArrayList<Reservation>(reservations);
	}

	public void setEmployees(ArrayList<Employee> employees) {
		this.employees = new ArrayList<Employee>(employees);
	}

	// getters with deep copies
	public ArrayList<Room> getRooms() {
		return new ArrayList<Room>(rooms);
	}

	public ArrayList<Reservation> getReservations() {
		return new ArrayList<Reservation>(reservations);
	}

	public ArrayList<Employee> getEmployees() {
		return new ArrayList<Employee>(employees);
	}

	@Override
	public String toString() {
		StringBuilder str = new StringBuilder();
		str.append("This is all the inforamtion for what you  requested.");
		// display rooms array list
		if (rooms != null && !rooms.isEmpty()) {
			str.append("rooms list: \n");
			for (Room r : rooms) {
				str.append(r.toString() + "\n");
			}
		}
		// display reservations arrayList
		if (reservations != null && !reservations.isEmpty()) {
			str.append("reservations: \n");
			for (Reservation re : reservations) {
				str.append(re.toString() + "\n");
			}

		}
		// display employees arrayList
		if (employees != null && !employees.isEmpty()) {
			str.append("employees list: \n");
			for (Employee e : employees) {
				str.append(e.toString() + "\n");
			}
		}
		return str.toString();
	}

	// method to add a employee
	public void addEmployee(Employee employee) {

		for (Employee e : employees) {

			if (e.getEmployeeID().equals(employee.getEmployeeID())) {
				throw new EmployeeExistsException("Empployee " + e.getEmployeeID() + " is already registered.");
			}
		}
			employees.add(new Employee(employee));

		
	}

	// method to add a room to the hotel
	public void addRoom(Room room) {
		// throw exception if this room already exists
		for (Room r : rooms) {
			if (r.getRoomNumber() == room.getRoomNumber()) {

				throw new RoomExistsException("Room already exists.");
			}
		}
		rooms.add(room);

	}

	// method to add a reservation to the hotel
	public void addReservation(Reservation reservation) {

		// throw exception if this room already exists
		for (Reservation r : reservations) {
			if (r.getRoom().getRoomNumber() == (r.getRoom().getRoomNumber())) {
				throw new RoomExistsException("Room already reserved");
			}
		}
		reservations.add(reservation);

	}

	// method to cancel a reservation
	public void cancelReservation(String reservationNumber) {

	try {
		for(int index=0; index<reservations.size(); index++) {
	Reservation reservation=reservations.get(index);
			 String currrentResNum=reservations.get(index).getGuest().getReservationNumber();
		
				if (currrentResNum !=null && currrentResNum.equals(reservationNumber)) {
					
			
					reservations.remove(index);			
				}
			}
	}
		catch(ReservationNotFoundException e)
		{
			System.out.println("No reservation with that number was found.");
		}
		}
	

	// method to find information about a specific room
	public Room infoAboutRoom(int roomNumber) {

		for (Room room : rooms) {
			if (room !=null && room.getRoomNumber() == roomNumber) {
				return room;
			}
		}

		return null;
	}

// method to find information about a specific guest
	public Guest infoAboutGuest(String reservationNumber) {

		for (Reservation reservation : reservations) {
			Guest g = reservation.getGuest();
			if (g != null && g.getReservationNumber().equals(reservationNumber)) {
				return g;
			}
		}

		return null;
	}

	// method to find information about a specific employee
	public Employee infoAboutEmployee(String employeeID) {

		for (Employee e : employees) {

			if (e != null && e.getEmployeeID().equals(employeeID)) {

				return e;
			}
		}

		return null;
	}
}
package HotelReservations;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class clientCode {
	public static void main(String[] args) {

		String firstName;
		String lastName;
		Gender gender;
		String address;
		LocalDate birthDate;
		String street;
		String city;
		String state;
		String zipCode;
		String reservationNumber;
		String phoneNumber;
		String email;
		int roomNumber;
		String roomType;
		double nightlyRate;
		String employeeID;
		String role;
		String department;
		BookingStatus bookingStatus;
		LocalDate checkInDate;
		LocalDate checkOutDate;
		
		Scanner keyboard = new Scanner(System.in);

		Hotel hotel = new Hotel(); // instantiate a hotel object
		Room room = new Room();
		Guest guest=null;
//make a menu driven interface
		System.out.println("Welcome to the Mann Family Hotel!");

		// while loop to keep asking until they chose 7
		int choice = 0;
		while (choice != 8) {
			System.out.println(
					"\nPlease chose:\n"
					+ "1.Book a reservation"
					+"\n2.Cancel a reservation"
					+"\n3.View room informantion"
					+ "\n\n4.Add a guest\n"
					+ "5.View guest information\n\n"
					+ "6.Add a employee\n"
					+ "7.View employee information\n\n"
					+ "8.To end the program");
			choice = keyboard.nextInt();
			keyboard.nextLine();

			switch (choice) {
			case 1:
				//1.book a reservation
				if(guest==null) {
			System.out.println("You must add a guest first! Please chose option 4 before booking a room:");
			break;
			}
				System.out.println("we will now book a room:");
				
				// prompt user for room type
				System.out.println("Please pick a room type:");
				roomType = keyboard.nextLine();

				// prompt user for nightly rate
				System.out.println("Please enter the nightly rate:(must be more than $100)");
				nightlyRate = keyboard.nextDouble();
				keyboard.nextLine();
				
				if (nightlyRate < 100) {
					throw new InvalidRateException("You must pay atleast $100.");
				}
				
				System.out.println("Please enter the room number that you want to reserve:");
				roomNumber=keyboard.nextInt();
				keyboard.nextLine();
				
				while(roomNumber<=0) {
					System.out.println("That room does not exits. Please re-enter the room number that you want to reserve:");
					roomNumber=keyboard.nextInt();
					keyboard.nextLine();
				}
				boolean roomExists=false;
					for (Room r : hotel.getRooms()) {
						if (r.getRoomNumber() == roomNumber) {
							roomExists=true;
							break;
						}
					}
						if(roomExists) {
							throw new RoomExistsException("Room number " + roomNumber + " already exists.");
							
						}

						room = new Room(roomNumber, roomType, true, nightlyRate);
						hotel.addRoom(room);
			
				//validate to make sure the check out date is after the check in date 
				
					System.out.println("Please enter your check in date(yyyy-MM-dd):");
					String st = keyboard.nextLine();
					checkInDate = LocalDate.parse(st);
					System.out.println("Please enter your check out date(yyyy-MM-dd):");
					String stl = keyboard.nextLine();
					checkOutDate = LocalDate.parse(stl);
					try {
					//calls the constructor that checks the date
						bookingStatus=BookingStatus.CONFIRMED;
						 Reservation reservation = new Reservation(room, guest, bookingStatus, checkInDate, checkOutDate);

							hotel.addReservation(reservation);
				System.out.println("Your booking status is: " + BookingStatus.CONFIRMED);
					
				} catch(IllegalArgumentException e) {
					System.out.println(e.getMessage());
				}
				
				break;
			case 2:
				//2.To cancel a reservation
			
				System.out.println("Enter the reservation number you want to cancel:");
				reservationNumber = keyboard.nextLine();
				try {
		
				hotel.cancelReservation(reservationNumber);
				}
				catch(ReservationNotFoundException e) {
System.out.println(e.getMessage());
				}
				break;
			case 3:
				//3.To view info about a room
				System.out.println("enter the guest's room number:");
				roomNumber = keyboard.nextInt();
				keyboard.nextLine();
				Room r=hotel.infoAboutRoom( roomNumber);
				if(r!=null){
					System.out.println("Room Information:");
					System.out.println(r);
				}

			break;
			case 4:
				//4.To add a guest
				System.out.println("Adding a guest:");

				// prompt user for first name
				System.out.println("Enter your first name:");
				firstName = keyboard.nextLine();

				// prompt user for last name
				System.out.println("Enter your last name:");
				lastName = keyboard.nextLine();

				// prompt user for gender
				System.out.println("Enter your gender(M,F):");
				String input = keyboard.nextLine().toUpperCase();
				gender = Gender.valueOf(input);

				// prompt user for birth date
				System.out.println("Enter your birthdate(yyyy-MM-dd):");
				String s = keyboard.nextLine();
				birthDate = LocalDate.parse(s); // convert from LocalDate to String

				// prompt user for address
				System.out.println("Enter your street:");
				street = keyboard.nextLine();
				System.out.println("Enter your city:");
				city = keyboard.nextLine();
				System.out.println("Enter your state:");
				state = keyboard.nextLine();
				System.out.println("Enter your zipcode:");
				zipCode = keyboard.nextLine();

				// create address object
				Address addressObject = new Address(street, city, state, zipCode);

				// create a person object to hold all these details
				Person person = new Person(firstName, lastName, gender, addressObject, s);

				// prompt user for reservation number
				System.out.println("reservation number:");
				reservationNumber = keyboard.nextLine();

				// prompt user for phone number
				System.out.println("phone number:");
				phoneNumber = keyboard.nextLine();

				// prompt user for email
				System.out.println("email:");
				email = keyboard.nextLine();

				// create guest object
				 guest = new Guest(firstName, lastName, gender, addressObject, s, reservationNumber, phoneNumber, email);
				System.out.println("guest added");

				break;
			case 5:
				//5.To view info about a guest
				System.out.println("enter the guest's reservation number:");
				reservationNumber = keyboard.nextLine();
				
				Guest guests=hotel.infoAboutGuest(reservationNumber);
				if(guests!=null){
					System.out.println("Guest Information:");
					System.out.println(guests);
				}
				break;
			case 6:
				//6.To add a employee
				System.out.println("we will now add a employee:");
				// prompt user for first name
				System.out.println("Enter your first name:");
				firstName = keyboard.nextLine();

				// prompt user for last name
				System.out.println("Enter your last name:");
				lastName = keyboard.nextLine();

				// prompt user for gender
				System.out.println("Enter your gender(M,F):");
				String inputa = keyboard.nextLine().toUpperCase();
				gender = Gender.valueOf(inputa);

				// prompt user for birth date
				System.out.println("Enter your birthdate(yyyy-MM-dd):");
				String str = keyboard.nextLine();
				birthDate = LocalDate.parse(str); // convert from LocalDate to String

				// prompt user for address
				System.out.println("Enter your street:");
				street = keyboard.nextLine();
				System.out.println("Enter your city:");
				city = keyboard.nextLine();
				System.out.println("Enter your state:");
				state = keyboard.nextLine();
				System.out.println("Enter your zipcode:");
				zipCode = keyboard.nextLine();

				// create address object
				Address addressObj = new Address(street, city, state, zipCode);
				// prompt for user id
				System.out.println("what is your employee ID:");
				employeeID = keyboard.nextLine();
				// prompt for role
				System.out.println("what is your job in the hotel:");
				role = keyboard.nextLine();
				// prompt for department
				System.out.println("what is your departmnet:");
				department = keyboard.nextLine();
				// create employee object
				Employee employee = new Employee(firstName, lastName, gender, addressObj, str, employeeID, role,
						department);
				hotel.addEmployee(employee);
				
				break;
			case 7:
				//7.To view employee details
				System.out.println("enter the employee ID to search:");
				employeeID = keyboard.nextLine();

				Employee em=hotel.infoAboutEmployee(employeeID);
				if(em!=null){
					System.out.println("Employee Information:");
					System.out.println(em);
				}
				break;
			case 8:
				System.out.println("We hope you enjoyed your stay!!\nCome again soon!!");
				System.exit(1);// end program
				
				
		}
	}
}}
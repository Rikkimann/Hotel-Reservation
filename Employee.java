package HotelReservations;

public class Employee extends Person {

	private String employeeID;
	private String role;
	private String department;

	// constructor NEED TO VALIDATE!!!!!
	public Employee(String firstName, String lastName, Gender gender, Address address, String birthDate,
			String employeeID, String role, String department) {
		super(firstName, lastName, gender, address, birthDate);
		this.employeeID = employeeID;
		this.role = role;
		this.department = department;
	}

	// copy constructor
	public Employee(Employee e) {
		super(e.getFirstName(), e.getLastName(), e.getGender(), e.getAddress(), e.getBirthDate());
		this.employeeID = e.employeeID;
		this.role = e.role;
		this.department = e.department;
	}

	// method to setEmployeeID
	public void setEmployeeID(String employeeID) {
		if (employeeID != null)
			this.employeeID = employeeID;
	}

	// method to setRole
	public void setRole(String role) {
		if (role != null)
			this.role = role;
	}

	// method to setDepartment
	public void setDepartment(String department) {
		if (department != null)
			this.department = department;
	}

	// method to getEmployeeID
	public String getEmployeeID() {
		return employeeID;
	}

	// method to getDepartment
	public String getDepartment() {
		return department;
	}

	// method to getRole
	public String getRole() {
		return role;
	}

	@Override
	// toString method
	public String toString() {
		StringBuilder str = new StringBuilder();
		str.append(super.toString());
		str.append("\nemployee ID: " + employeeID);
		str.append("\nrole: " + role);
		str.append("\ndepartment: " + department);
		return str.toString();
	}

	// equals method
	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null)
			return false;
		if (this.getClass() != o.getClass())
			return false;
		Employee other = (Employee) o; // cast o to other

		if (this.employeeID == null) {
			if (other.employeeID != null)
				return false;
		}

		else if (!(this.employeeID.equals(other.employeeID)))
			return false;


		return true;
	}
}

package net.javaguides.sms.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "employees")
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "first_name", nullable = false)
	private String firstName;

	@Column(name = "last_name")
	private String lastName;

	@Column(name = "email", nullable = false, unique = true)
	private String email;

	// NEW FIELDS
	@Column(name = "department")
	private String department;

	@Column(name = "salary")
	private Double salary;

	@Column(name = "phone")
	private String phone;

	@Column(name = "role")
	private String role;

	public Employee() {}

	public Employee(String firstName, String lastName, String email,
					String department, Double salary, String phone, String role) {

		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.department = department;
		this.salary = salary;
		this.phone = phone;
		this.role = role;
	}

	// GETTERS & SETTERS

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }

	public String getFirstName() { return firstName; }
	public void setFirstName(String firstName) { this.firstName = firstName; }

	public String getLastName() { return lastName; }
	public void setLastName(String lastName) { this.lastName = lastName; }

	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }

	public String getDepartment() { return department; }
	public void setDepartment(String department) { this.department = department; }

	public Double getSalary() { return salary; }
	public void setSalary(Double salary) { this.salary = salary; }

	public String getPhone() { return phone; }
	public void setPhone(String phone) { this.phone = phone; }

	public String getRole() { return role; }
	public void setRole(String role) { this.role = role; }
}

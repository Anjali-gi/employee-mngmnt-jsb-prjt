package net.javaguides.sms.service;

import java.util.List;
import net.javaguides.sms.entity.Employee;

public interface EmployeeService {

	List<Employee> getAllEmployees();

	Employee saveEmployee(Employee employee);

	Employee getEmployeeById(Long id);

	Employee updateEmployee(Employee employee);

	void deleteEmployeeById(Long id);



	List<Employee> searchEmployees(String keyword);

}
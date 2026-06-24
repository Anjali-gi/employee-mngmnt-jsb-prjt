package net.javaguides.sms.service.impl;

import java.util.List;

import net.javaguides.sms.entity.Employee;
import net.javaguides.sms.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import net.javaguides.sms.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	private EmployeeRepository employeeRepository;

	public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	@Override
	public List<Employee> getAllEmployees() {
		return employeeRepository.findAll();
	}

	@Override
	public Employee saveEmployee(Employee employee) {
		return employeeRepository.save(employee);
	}

	@Override
	public Employee getEmployeeById(Long id) {
		return employeeRepository.findById(id).orElse(null);
	}

	@Override
	public Employee updateEmployee(Employee employee) {
		return employeeRepository.save(employee);
	}

	@Override
	public void deleteEmployeeById(Long id) {
		employeeRepository.deleteById(id);
	}


	@Override
	public List<Employee> searchEmployees(String keyword) {
		return employeeRepository.search(keyword);
	}

}
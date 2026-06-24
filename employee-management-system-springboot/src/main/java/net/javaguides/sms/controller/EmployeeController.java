package net.javaguides.sms.controller;

import net.javaguides.sms.entity.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import net.javaguides.sms.service.EmployeeService;

@Controller
public class EmployeeController {

	private EmployeeService employeeService;

	public EmployeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}

	// LIST EMPLOYEES
	@GetMapping("/employees")
	public String listEmployees(Model model) {
		model.addAttribute("employees", employeeService.getAllEmployees());
		return "employees";   // employees.html
	}

	// CREATE FORM
	@GetMapping("/employees/new")
	public String createEmployeeForm(Model model) {
		Employee employee = new Employee();
		model.addAttribute("employee", employee);
		return "create_employee";   // create_employee.html
	}

	// SAVE NEW EMPLOYEE (WITH EMAIL UNIQUE VALIDATION)
	@PostMapping("/employees")
	public String saveEmployee(@ModelAttribute("employee") Employee employee,
							   Model model) {

		try {
			employeeService.saveEmployee(employee);
			return "redirect:/employees";

		} catch (Exception e) {
			model.addAttribute("employee", employee);
			model.addAttribute("errorMessage", "Email already exists. Enter a different email.");
			return "create_employee";
		}
	}

	// EDIT FORM
	@GetMapping("/employees/edit/{id}")
	public String editEmployeeForm(@PathVariable Long id, Model model) {
		model.addAttribute("employee", employeeService.getEmployeeById(id));
		return "edit_employee";
	}

	// UPDATE EMPLOYEE (WITH EMAIL UNIQUE VALIDATION)
	@PostMapping("/employees/{id}")
	public String updateEmployee(@PathVariable Long id,
								 @ModelAttribute("employee") Employee employee,
								 Model model) {

		try {
			Employee existingEmployee = employeeService.getEmployeeById(id);
			existingEmployee.setFirstName(employee.getFirstName());
			existingEmployee.setLastName(employee.getLastName());
			existingEmployee.setEmail(employee.getEmail());

			existingEmployee.setDepartment(employee.getDepartment());
			existingEmployee.setSalary(employee.getSalary());
			existingEmployee.setPhone(employee.getPhone());
			existingEmployee.setRole(employee.getRole());


			employeeService.updateEmployee(existingEmployee);
			return "redirect:/employees";

		} catch (Exception e) {
			model.addAttribute("employee", employee);
			model.addAttribute("errorMessage", "Email already exists. Enter a different email.");
			return "edit_employee";
		}
	}

	// DELETE EMPLOYEE
	@GetMapping("/employees/{id}")
	public String deleteEmployee(@PathVariable Long id) {
		employeeService.deleteEmployeeById(id);
		return "redirect:/employees";



	}


	@GetMapping("/employees/search")
	public String searchEmployees(@RequestParam("keyword") String keyword, Model model) {
		model.addAttribute("employees", employeeService.searchEmployees(keyword));
		model.addAttribute("keyword", keyword);
		return "employees";
	}

}

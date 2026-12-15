package org.jsp.springboot_employee.service;

import java.util.List;
import org.jsp.springboot_employee.entity.Employee;
import org.jsp.springboot_employee.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
	private final EmployeeRepository repository;

	public EmployeeService(EmployeeRepository repository) {
		this.repository = repository;
	}

	public Employee save(Employee employee) {
		return repository.save(employee);
	}

	public List<Employee> saveAll(List<Employee> employees) {

		return repository.saveAll(employees);
	}

	public List<Employee> findAll() {
		return repository.findAll();
	}

	public Employee findById(Integer id) {
		return repository.findById(id).orElse(null);
	}

	public Employee update(Employee employee) {
		return repository.save(employee);
	}

	public Employee partialUpdate(Integer id, Employee changes) {
		Employee current = findById(id);
		if (current == null)
			return null;
		if (changes.getName() != null)
			current.setName(changes.getName());
		if (changes.getEmail() != null)
			current.setEmail(changes.getEmail());
		if (changes.getDepartment() != null)
			current.setDepartment(changes.getDepartment());
		if (changes.getSalary() != null)
			current.setSalary(changes.getSalary());
		return repository.save(current);
	}

	public void deleteById(Integer id) {
		repository.deleteById(id);
	}

	public void deleteAll() {
		repository.deleteAll();
	}
}

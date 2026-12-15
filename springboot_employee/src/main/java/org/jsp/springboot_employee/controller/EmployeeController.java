package org.jsp.springboot_employee.controller;

import java.util.List;
import org.jsp.springboot_employee.entity.Employee;
import org.jsp.springboot_employee.service.EmployeeService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {
	private final EmployeeService service;

	public EmployeeController(EmployeeService service) {
		this.service = service;
	}

	@PostMapping("/save")
	public Employee save(@RequestBody Employee employee) {
		return service.save(employee);
	}

	@PostMapping("/saveall")
	public List<Employee> saveAll(@RequestBody List<Employee> employees) {
		return service.saveAll(employees);
	}

	@GetMapping("/fetch")
	public List<Employee> findAll() {
		return service.findAll();
	}

	@GetMapping("/fetch/{id}")
	public Employee findById(@PathVariable Integer id) {
		return service.findById(id);
	}

	@PutMapping("/update")
	public Employee update(@RequestBody Employee employee) {
		return service.update(employee);
	}

	@PatchMapping("/partial/{id}")
	public Employee partialUpdate(@PathVariable Integer id, @RequestBody Employee changes) {
		return service.partialUpdate(id, changes);
	}

	@DeleteMapping("/delete/{id}")
	public void delete(@PathVariable Integer id) {
		service.deleteById(id);
	}

	@DeleteMapping("/delall")
	public void deleteAll() {
		service.deleteAll();
	}
}

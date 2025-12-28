package com.codegnan.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.codegnan.model.Employee;
import com.codegnan.service.EmployeeService;

@Controller
@RequestMapping("/employees")
public class EmployeeController {
private final EmployeeService service;

public EmployeeController(EmployeeService service) {
	super();
	this.service = service;
}
//list employees
@RequestMapping(method=RequestMethod.GET)
public ModelAndView listEmployees() {
	List<Employee>employees=service.getAllEmployees();
	return new ModelAndView("employee-list","employees",employees);
}
@RequestMapping(value="/new",method=RequestMethod.GET)
public ModelAndView showForm() {
	return new ModelAndView("employee-form","employee",new Employee());
}
@RequestMapping(method=RequestMethod.POST)
public String saveEmployee(@ModelAttribute("employee")Employee employee) {
	service.addEmployee(employee);
	return "redirect:/employees";
}
//edit form
@RequestMapping(value="/edit/{id}",method=RequestMethod.GET)
public ModelAndView editEmployee(@PathVariable Long id) {
	Employee employee=service.getEmployeeById(id);
	return new ModelAndView("employee-form","employee",employee);
}
//delete employee
@RequestMapping(value="/delete/{id}",method=RequestMethod.GET)
public String deleteEmployee(@PathVariable Long id) {
	service.deleteEmployee(id);
	return "redirect:/employees";
}
}

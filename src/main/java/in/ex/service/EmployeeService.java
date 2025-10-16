package in.ex.service;

import java.util.List;
import java.util.Map;

import in.ex.model.Employee;

public interface EmployeeService {

	//create
	
	public Employee createEmployee(Employee emp);
	
	//update
	public Employee updateEmployee(Employee emp, Integer id);
	
	//getOne
	public Employee getOneEMployee(Integer id);
	
	//getALl
	public List<Employee> getAll();
	
	//delete
	public void deleteEmployee(Integer id);
	
	//path operation
	public Employee PatchEmployee(int id, Map<String, Object> fields);
	
}

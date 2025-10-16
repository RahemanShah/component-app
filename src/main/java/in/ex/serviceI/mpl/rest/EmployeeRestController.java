package in.ex.serviceI.mpl.rest;

import java.net.http.HttpHeaders;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.ex.model.Employee;
import in.ex.service.EmployeeService;
import in.ex.serviceI.mpl.Exc.EmployeeException;

@RestController
@RequestMapping("/api/wipro/")
public class EmployeeRestController {

	@Autowired
	private EmployeeService empService;
	
	private Logger log = LoggerFactory.getLogger(EmployeeRestController.class);
	
	
	@PostMapping("/")
	public ResponseEntity<Employee> createEmployee(@RequestBody Employee emp){
		
		log.info("Received request to create employee: {}", emp);
		Employee createEmployee = empService.createEmployee(emp);
		
		log.debug("Created employee: {}", createEmployee);
		return new ResponseEntity<Employee>(createEmployee, HttpStatus.CREATED);
	}
	
	
	
	@PutMapping("/{id}")
	public ResponseEntity<Employee> updateEmployee(
			@RequestBody Employee emp, 
			@PathVariable Integer id) {
		
		log.info("Updating employee with ID {}: {}", id, emp);
		Employee updateEmployee = empService.updateEmployee(emp, id);
		return new ResponseEntity<Employee>(updateEmployee, HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Employee> getOneEMployee(@PathVariable Integer id) {
		
		log.info("Fetching employee with ID: {}", id);
		Employee oneEMployee = empService.getOneEMployee(id);
		return new ResponseEntity<Employee>(oneEMployee, HttpStatus.OK);
	}

	@GetMapping("/")
	public ResponseEntity<List<Employee>> getAll(){
		
		 log.info("Fetching all employees");
		List<Employee> getAllEmp = empService.getAll();
		return new ResponseEntity<List<Employee>>(getAllEmp, HttpStatus.OK);
	}
	
	@DeleteMapping("/{id}")
	public void deleteEmployee(@PathVariable Integer id) {
		
		log.info("Deleting employee with ID: {}", id);
		empService.deleteEmployee(id);
	}
	
	//patch operation
	
	@PatchMapping("/{id}")
    public ResponseEntity<?> patchEmployee(@PathVariable int id, @RequestBody Map<String, Object> fields) {
        log.info("PATCH request received for Employee ID: {} with fields: {}", id, fields);
        try {
            Employee updatedEmployee = empService.PatchEmployee(id, fields);
            if (updatedEmployee == null) {
                log.warn("Employee with ID: {} not found", id);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee not found with ID: " + id);
            }
            log.info("Employee with ID: {} patched successfully", id);
            return ResponseEntity.ok(updatedEmployee);
        } catch (Exception e) {
            log.error("Error while patching employee with ID: {}", id, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error updating employee: " + e.getMessage());
        }
    }
}

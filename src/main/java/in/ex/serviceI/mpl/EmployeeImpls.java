package in.ex.serviceI.mpl;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import in.ex.model.Employee;
import in.ex.repo.EmployeeRepo;
import in.ex.service.EmployeeService;
import in.ex.serviceI.mpl.Exc.EmployeeException;

@Service
public class EmployeeImpls implements EmployeeService {

	@Autowired
	private EmployeeRepo empRepo;

	// create

	@Override
	public Employee createEmployee(Employee emp) {

		Employee employee = new Employee();

		employee.setId(emp.getId());
		employee.setLoc(emp.getLoc());
		employee.setName(emp.getName());
		employee.setEmail(emp.getEmail());
		employee.setPhone(emp.getPhone());

		return empRepo.save(employee);
	}

	// update

	@Override
	public Employee updateEmployee(Employee emp, Integer id) {

		Employee orElseThrow = 
				empRepo.findById(id).orElseThrow(() -> new EmployeeException("not found: " + id));
		
		orElseThrow.setLoc(emp.getLoc());
		orElseThrow.setName(emp.getName());
		orElseThrow.setPhone(emp.getPhone());
		orElseThrow.setEmail(emp.getEmail());

		return empRepo.save(orElseThrow);

	}

	// getOne

	@Override
	public Employee getOneEMployee(Integer id) {

		return empRepo.findById(id).orElseThrow(() -> new EmployeeException("not found: " + id));
	}

	// patch

	@Override
	public Employee PatchEmployee(int id, Map<String, Object> fields) {
	    Optional<Employee> existingProduct = empRepo.findById(id);

	    if (existingProduct.isPresent()) {
	        fields.forEach((key, value) -> {
	            Field field = ReflectionUtils.findField(Employee.class, key);
	            field.setAccessible(true);
	            ReflectionUtils.setField(field, existingProduct.get(), value);
	        });
	        return empRepo.save(existingProduct.get());
	    }
	    return null; // or throw exception if product not found
	}


	// getALl

	@Override
	public List<Employee> getAll() {
		return empRepo.findAll();
	}

	// delete

	@Override
	public void deleteEmployee(Integer id) {
		boolean existsById = empRepo.existsById(id);
		if (existsById) {
			empRepo.deleteById(id);
		}

	}

}

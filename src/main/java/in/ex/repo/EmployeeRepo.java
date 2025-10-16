package in.ex.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ex.model.Employee;

public interface EmployeeRepo extends JpaRepository<Employee, Integer>{

}

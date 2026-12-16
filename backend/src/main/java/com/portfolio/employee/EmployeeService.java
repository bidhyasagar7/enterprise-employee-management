package com.portfolio.employee;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
@Service public class EmployeeService {
 private final EmployeeRepository employees; private final DepartmentRepository departments;
 public EmployeeService(EmployeeRepository e,DepartmentRepository d){employees=e;departments=d;}
 public Employee get(Long id){return employees.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Employee not found"));}
 @Transactional public Employee save(Long id,EmployeeInput input){Employee e=id==null?new Employee():get(id); e.name=input.name().trim();e.email=input.email().trim();e.title=input.title().trim();e.department=departments.findById(input.departmentId()).orElseThrow(()->new ResponseStatusException(HttpStatus.BAD_REQUEST,"Unknown department"));return employees.save(e);}
 @Transactional public void delete(Long id){employees.delete(get(id));}
}

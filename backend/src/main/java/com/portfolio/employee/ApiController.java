package com.portfolio.employee;
import java.util.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
@RestController @RequestMapping("/api") public class ApiController {
 private final EmployeeRepository employees; private final DepartmentRepository departments; private final EmployeeService service;
 public ApiController(EmployeeRepository e,DepartmentRepository d,EmployeeService s){employees=e;departments=d;service=s;}
 @GetMapping("/employees") public Page<Employee> list(@RequestParam(defaultValue="") String q,@RequestParam(required=false) Long department,@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="10") int size){return employees.search(q,department,PageRequest.of(Math.max(0,page),Math.max(1,Math.min(100,size)),Sort.by("name","id")));}
 @GetMapping("/employees/{id}") public Employee get(@PathVariable Long id){return service.get(id);}
 @PostMapping("/employees") @ResponseStatus(HttpStatus.CREATED) public Employee create(@Valid @RequestBody EmployeeInput input){return service.save(null,input);}
 @PutMapping("/employees/{id}") public Employee update(@PathVariable Long id,@Valid @RequestBody EmployeeInput input){return service.save(id,input);}
 @DeleteMapping("/employees/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){service.delete(id);}
 public record DepartmentInput(@NotBlank @Size(max=120) String name){}
 @GetMapping("/departments") public List<Department> departments(){return departments.findAll(Sort.by("name"));}
 @PostMapping("/departments") @ResponseStatus(HttpStatus.CREATED) public Department createDepartment(@Valid @RequestBody DepartmentInput input){Department d=new Department();d.name=input.name().trim();return departments.save(d);}
 @PutMapping("/departments/{id}") public Department updateDepartment(@PathVariable Long id,@Valid @RequestBody DepartmentInput input){Department d=departments.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));d.name=input.name().trim();return departments.save(d);}
 @DeleteMapping("/departments/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void deleteDepartment(@PathVariable Long id){if(employees.countByDepartmentId(id)>0)throw new ResponseStatusException(HttpStatus.CONFLICT,"Department has employees");departments.deleteById(id);}
 @GetMapping("/stats") public Map<String,Long> stats(){return Map.of("employees",employees.count(),"departments",departments.count());}
}

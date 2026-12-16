package com.portfolio.employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.domain.*;
public interface EmployeeRepository extends JpaRepository<Employee,Long> {
 @Query("select e from Employee e where (lower(e.name) like lower(concat('%',:q,'%')) or lower(e.email) like lower(concat('%',:q,'%'))) and (:department is null or e.department.id=:department)") Page<Employee> search(String q,Long department,Pageable pageable);
 long countByDepartmentId(Long id);
}

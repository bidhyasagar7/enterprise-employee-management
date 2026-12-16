package com.portfolio.employee;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Optional;
import org.springframework.web.server.ResponseStatusException;
class EmployeeServiceTest {
 @Test void createsEmployee(){var e=mock(EmployeeRepository.class);var d=mock(DepartmentRepository.class);var department=new Department();department.id=1L;when(d.findById(1L)).thenReturn(Optional.of(department));when(e.save(any())).thenAnswer(i->i.getArgument(0));var result=new EmployeeService(e,d).save(null,new EmployeeInput("Alex","alex@example.com","Engineer",1L));assertEquals("Alex",result.name);assertSame(department,result.department);}
 @Test void rejectsMissingEmployee(){var e=mock(EmployeeRepository.class);when(e.findById(9L)).thenReturn(Optional.empty());assertThrows(ResponseStatusException.class,()->new EmployeeService(e,mock(DepartmentRepository.class)).get(9L));}
}

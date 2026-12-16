package com.portfolio.employee;
import jakarta.validation.constraints.*;
public record EmployeeInput(@NotBlank @Size(max=120) String name,@NotBlank @Email @Size(max=200) String email,@NotBlank @Size(max=120) String title,@NotNull Long departmentId){}

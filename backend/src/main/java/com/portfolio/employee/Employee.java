package com.portfolio.employee;
import jakarta.persistence.*;
@Entity public class Employee { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @Column(nullable=false) public String name; @Column(nullable=false,unique=true) public String email; @Column(nullable=false) public String title; @ManyToOne(optional=false) public Department department; }

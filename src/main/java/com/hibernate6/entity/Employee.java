package com.hibernate6.entity;

import jakarta.persistence.*;

@Entity
@Table(name="employeeinfo")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int empId;
    @Column(name = "emp_name")
    private String eName;
    private double eSalary;

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String geteName() {
        return eName;
    }

    public void seteName(String eName) {
        this.eName = eName;
    }

    public double geteSalary() {
        return eSalary;
    }

    public void seteSalary(double eSalary) {
        this.eSalary = eSalary;
    }

    public String toString(){
        return empId+" "+eName+" "+eSalary;
    }
}

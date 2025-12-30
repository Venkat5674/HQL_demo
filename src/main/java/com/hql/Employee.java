package com.hql;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int empid;
    private String empname;
    private double empsal;
    private String empadd;

    public Employee() {
        super();
    }

    public Employee(int empid, String empname, double empsal, String empadd) {
        super();
        this.empid = empid;
        this.empname = empname;
        this.empsal = empsal;
        this.empadd = empadd;
    }

    public int getEmpid() {
        return empid;
    }

    public void setEmpid(int empid) {
        this.empid = empid;
    }

    public String getEmpname() {
        return empname;
    }

    public void setEmpname(String empname) {
        this.empname = empname;
    }

    public double getEmpsal() {
        return empsal;
    }

    public void setEmpsal(double empsal) {
        this.empsal = empsal;
    }

    public String getEmpadd() {
        return empadd;
    }

    public void setEmpadd(String empadd) {
        this.empadd = empadd;
    }

    @Override
    public String toString() {
        return "Employee [empid=" + empid + ", empname=" + empname + ", empsal=" + empsal + ", empadd=" + empadd + "]";
    }
}

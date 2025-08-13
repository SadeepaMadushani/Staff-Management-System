package com.system;

import java.util.Date;

public class Employee {
	
    private int emp_id;
    private String emp_name;
    private String address;
    private Date dob;
    private String email;
    private String mobile;
    private int dep_id;
    private int job_id;
    private int salary;
    private String dp_src;

    public Employee(int emp_id, String emp_name, String address, Date dob, String email, String mobile, int dep_id, int job_id, int salary, String dp_src) {
        this.emp_id = emp_id;
        this.emp_name = emp_name;
        this.address = address;
        this.dob = dob;
        this.email = email;
        this.mobile = mobile;
        this.dep_id = dep_id;
        this.job_id = job_id;
        this.salary = salary;
        this.dp_src = dp_src;
    }

    public Employee(int emp_id, String emp_name, String dp_src) {
        this.emp_id = emp_id;
        this.emp_name = emp_name;
        this.dp_src = dp_src;
    }

    public int getEmp_id() {
        return this.emp_id;
    }

    public void setEmp_id(int emp_id) {
        this.emp_id = emp_id;
    }

    public String getEmp_name() {
        return this.emp_name;
    }

    public void setEmp_name(String emp_name) {
        this.emp_name = emp_name;
    }

    public String getAddress() {
        return this.address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Date getDob() {
        return this.dob;
    }

    public void setDob(Date dob) {
        this.dob = dob;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return this.mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public int getDep_id() {
        return this.dep_id;
    }

    public void setDep_id(int dep_id) {
        this.dep_id = dep_id;
    }

    public int getJob_id() {
        return this.job_id;
    }

    public void setJob_id(int job_id) {
        this.job_id = job_id;
    }

    public int getSalary() {
        return this.salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public String getDp_src() {
        return this.dp_src;
    }

    public void setDp_src(String dp_src) {
        this.dp_src = dp_src;
    }
}

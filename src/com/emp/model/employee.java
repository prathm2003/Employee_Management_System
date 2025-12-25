package com.emp.model;

import com.emp.util.IdGenerator;

public class employee {
    private String ID;
    private String Name;
    private int age;
    private double Salary;
    private String phone;
    private String email;
    private String password;

    public employee(String name, int age, double salary, String phone, String email, String password) {
        Name = name;
        this.age = age;
        Salary = salary;
        this.phone = phone;
        this.email = email;
        this.password = password;
        this.ID = new IdGenerator().generateEmpid();
    }

    public String getID() {
        return ID;
    }
    public String getName() {
        return Name;
    }
    public void setName(String name) {
        Name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getSalary() {
        return Salary;
    }

    public void setSalary(double salary) {
        Salary = salary;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "employee{" +
                "ID='" + ID + '\'' +
                ", Name='" + Name + '\'' +
                ", age=" + age +
                ", Salary=" + Salary +
                ", phone='" + phone + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}

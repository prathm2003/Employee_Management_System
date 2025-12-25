package com.emp.services;

import com.emp.model.admin;
import com.emp.model.employee;
import com.emp.repository.Datarepo;
import com.emp.util.IdGenerator;

import java.util.Objects;
import java.util.Scanner;

public class EmpserviceImplementation implements AdminService , EmployeeService {
    static String id = null;
    Scanner sc = new Scanner(System.in);
    public boolean login(String Eeid){
        if(Datarepo.store.containsKey(Eeid)){
            id = Eeid;
            return true;
        }
        return false;

    }
    public boolean Varify_admin(){
        System.out.print("Enter UserName: ");
        String user = sc.nextLine();
        System.out.print("Enter Password: ");
        String pass1 = sc.nextLine();
        admin a = new admin();
        if(user.equals(a.getUsername()) && pass1.equals(a.getPassword())){
            System.out.println("Successfully logged in");
            return true;
        }
        return false;
    }
    public String AddEmp(){
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Salary: ");
        double salary = sc.nextDouble();
        sc.nextLine();

        System.out.print("Phone: ");
        String phone = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        employee e1 = new employee(name,age,salary,phone,email,password);
        id = e1.getID();
        Datarepo.store.put(e1.getID(), e1);
        return "Employee Added Successfully";
    }

    public void ViewAllEmp() {
        System.out.println(Datarepo.store);
    }

    public void SearchEmp(String id) {

        if(Datarepo.store.containsKey(id)){
            System.out.println(Datarepo.store.get(id));
        }
        else {
            System.out.println("Employee not exist");
        }
    }
    public void UpdateEmpSal(String eid) {
        if(Datarepo.store.containsKey(eid)) {
            System.out.print("Enter New Updated Salary: ");
            double sal = sc.nextDouble();
            Datarepo.store.get(eid).setSalary(sal);
            System.out.println("Successfully updated Employee Salary");
        }
        else{
            System.out.println("Employee Doesn't Exist");
        }
    }

    public void DeleteEmp(String emid) {
        if(Datarepo.store.containsKey(emid)) {
            Datarepo.store.remove(emid);
            System.out.println("Successfully Deleted Employee");
        }
        else{
            System.out.println("Employee Doesn't Exist");
        }

    }

    public void ViewProfile(){
        System.out.println(Datarepo.store.get(id));
    }

    public void editdet() {
        System.out.println("1:Change Name");
        System.out.println("2:Change Age");
        System.out.println("3:Change Phone");
        System.out.println("4:Change Email");
        System.out.println("5:Change Password");
        System.out.print("Enter a Choice: ");
        int choice = sc.nextInt();
        sc.nextLine();
        switch (choice){
            case 1:
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                Datarepo.store.get(id).setName(name);
                break;
            case 2:
                System.out.print("Enter Age: ");
                int age = sc.nextInt();
                sc.nextLine();
                Datarepo.store.get(id).setAge(age);
                break;
            case 3:
                System.out.print("Enter Phone No.: ");
                String Phone = sc.nextLine();
                Datarepo.store.get(id).setPhone(Phone);
                break;
            case 4:
                System.out.print("Enter Email: ");
                String Email = sc.nextLine();
                Datarepo.store.get(id).setEmail(Email);
                break;
            case 5:
                System.out.print("Enter old Password: ");
                String firstpass = sc.nextLine();
                if(firstpass.equals(Datarepo.store.get(id).getPassword())){
                    System.out.print("New Password: ");
                    String newpass = sc.nextLine();
                    Datarepo.store.get(id).setPassword(newpass);
                }
                else{
                    System.out.println("Password Doesn't match");
                }
                break;
        }

    }


}

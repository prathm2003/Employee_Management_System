package com.emp.app;

import com.emp.services.AdminService;
import com.emp.services.EmployeeService;
import com.emp.services.EmpserviceImplementation;

import java.util.InputMismatchException;
import java.util.Scanner;

public class employeeapplication {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        EmpserviceImplementation service = new EmpserviceImplementation();

        while (true) {
            System.out.println("1. Admin Login");
            System.out.println("2. Employee Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    if (service.Varify_admin()) {
                        admin(service);
                    } else {
                        System.out.println("Invalid Admin Creds");
                    }
                    break;

                case 2:
                    System.out.print("Enter Employee ID: ");
                    String eid = sc.nextLine();

                    if (service.login(eid)) {
                        employee(service);
                    } else {
                        System.out.println("Invalid Employee ID");
                    }
                    break;

                case 3:
                    System.out.println("EXIT");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }


    public static void admin(AdminService service) {
        while (true) {
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee Salary");
            System.out.println("5. Delete Employee");
            System.out.println("6. Logout");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.println(service.AddEmp());
                    break;

                case 2:
                    service.ViewAllEmp();
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    String id = sc.nextLine();
                    service.SearchEmp(id);
                    break;

                case 4:
                    System.out.print("Enter Employee ID: ");
                    String eid = sc.nextLine();
                    service.UpdateEmpSal(eid);
                    break;

                case 5:
                    System.out.print("Enter Employee ID: ");
                    String did = sc.nextLine();
                    service.DeleteEmp(did);
                    break;

                case 6:
                    System.out.println("Logged Out");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    public static void employee(EmployeeService service) {
        while (true) {
            System.out.println("1. View Profile");
            System.out.println("2. Edit Profile");
            System.out.println("3. Logout");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    service.ViewProfile();
                    break;

                case 2:
                    service.editdet();
                    break;

                case 3:
                    System.out.println("Logged Out");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}

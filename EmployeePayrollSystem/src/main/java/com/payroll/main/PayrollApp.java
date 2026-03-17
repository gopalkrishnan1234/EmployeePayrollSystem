package com.payroll.main;

import com.payroll.dao.EmployeeDAO;
import com.payroll.dao.AttendanceDAO;
import com.payroll.dao.PayrollDAO;
import com.payroll.model.Employee;
import com.payroll.model.Attendance;
import com.payroll.service.PayrollService;

import java.util.Scanner;

public class PayrollApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeDAO empDAO = new EmployeeDAO();
        AttendanceDAO attDAO = new AttendanceDAO();
        PayrollDAO payDAO = new PayrollDAO();
        PayrollService service = new PayrollService();

        while(true){

            System.out.println("\n--- Employee Payroll System ---");

            System.out.println("1 Add Employee");
            System.out.println("2 View Employees");
            System.out.println("3 Record Attendance");
            System.out.println("4 Generate Payroll");
            System.out.println("5 View Payroll Report");
            System.out.println("6 Exit");

            int choice = sc.nextInt();

            switch(choice){

                case 1:

                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Designation: ");
                    String des = sc.nextLine();

                    System.out.print("Basic Salary: ");
                    double basic = sc.nextDouble();

                    System.out.print("Allowance: ");
                    double allow = sc.nextDouble();

                    System.out.print("Deduction: ");
                    double ded = sc.nextDouble();

                    Employee emp = new Employee(name, des, basic, allow, ded);

                    empDAO.addEmployee(emp);

                    break;

                case 2:

                    empDAO.viewEmployees();

                    break;

                case 3:

                    System.out.print("Employee ID: ");
                    int empId = sc.nextInt();

                    System.out.print("Days Present: ");
                    int days = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Month: ");
                    String month = sc.nextLine();

                    Attendance att = new Attendance(empId, days, month);

                    attDAO.addAttendance(att);

                    break;

                case 4:

                    System.out.print("Employee ID: ");
                    int id = sc.nextInt();

                    System.out.print("Basic Salary: ");
                    double b = sc.nextDouble();

                    System.out.print("Allowance: ");
                    double a = sc.nextDouble();

                    System.out.print("Deduction: ");
                    double d = sc.nextDouble();

                    System.out.print("Days Present: ");
                    int dp = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Month: ");
                    String m = sc.nextLine();

                    service.generatePayroll(id,m,b,a,d,dp);

                    break;

                case 5:

                    payDAO.viewPayroll();

                    break;

                case 6:

                    System.exit(0);

            }

        }

    }

}
package com.payroll.dao;

import com.payroll.model.Employee;
import com.payroll.util.DBConnection;

import java.sql.*;

public class EmployeeDAO {

    public void addEmployee(Employee e) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO employees(name,designation,basic_salary,allowance,deduction) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, e.getName());
            ps.setString(2, e.getDesignation());
            ps.setDouble(3, e.getBasicSalary());
            ps.setDouble(4, e.getAllowance());
            ps.setDouble(5, e.getDeduction());

            ps.executeUpdate();

            System.out.println("Employee Added");

        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }

    public void viewEmployees() {

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM employees");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " "
                        + rs.getString("name") + " "
                        + rs.getString("designation") + " "
                        + rs.getDouble("basic_salary")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}
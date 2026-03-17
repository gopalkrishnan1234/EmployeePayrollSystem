package com.payroll.dao;

import com.payroll.model.Payroll;
import com.payroll.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class PayrollDAO {

    public void savePayroll(Payroll p) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO payroll(emp_id,month,net_salary) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, p.getEmpId());
            ps.setString(2, p.getMonth());
            ps.setDouble(3, p.getNetSalary());

            ps.executeUpdate();

            System.out.println("Payroll Generated");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void viewPayroll() {

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM payroll");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("emp_id") + " "
                        + rs.getString("month") + " "
                        + rs.getDouble("net_salary")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}
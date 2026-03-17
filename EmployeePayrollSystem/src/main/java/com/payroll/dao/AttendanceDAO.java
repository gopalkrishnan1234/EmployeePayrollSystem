package com.payroll.dao;

import com.payroll.model.Attendance;
import com.payroll.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AttendanceDAO {

    public void addAttendance(Attendance a) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO attendance(emp_id,days_present,month) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, a.getEmpId());
            ps.setInt(2, a.getDaysPresent());
            ps.setString(3, a.getMonth());

            ps.executeUpdate();

            System.out.println("Attendance Recorded");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}
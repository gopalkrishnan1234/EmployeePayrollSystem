package com.payroll.model;

public class Attendance {

    private int empId;
    private int daysPresent;
    private String month;

    public Attendance(int empId, int daysPresent, String month) {

        this.empId = empId;
        this.daysPresent = daysPresent;
        this.month = month;
    }

    public int getEmpId() { return empId; }

    public int getDaysPresent() { return daysPresent; }

    public String getMonth() { return month; }

}
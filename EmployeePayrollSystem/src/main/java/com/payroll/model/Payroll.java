package com.payroll.model;

public class Payroll {

    private int empId;
    private String month;
    private double netSalary;

    public Payroll(int empId, String month, double netSalary) {

        this.empId = empId;
        this.month = month;
        this.netSalary = netSalary;
    }

    public int getEmpId() { return empId; }

    public String getMonth() { return month; }

    public double getNetSalary() { return netSalary; }

}
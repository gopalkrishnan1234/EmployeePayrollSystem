package com.payroll.model;

public class Employee {

    private int id;
    private String name;
    private String designation;
    private double basicSalary;
    private double allowance;
    private double deduction;

    public Employee(){}

    public Employee(String name, String designation,
                    double basicSalary, double allowance, double deduction) {

        this.name = name;
        this.designation = designation;
        this.basicSalary = basicSalary;
        this.allowance = allowance;
        this.deduction = deduction;
    }

    public int getId() { return id; }

    public String getName() { return name; }

    public String getDesignation() { return designation; }

    public double getBasicSalary() { return basicSalary; }

    public double getAllowance() { return allowance; }

    public double getDeduction() { return deduction; }

}
package com.payroll.service;

import com.payroll.dao.PayrollDAO;
import com.payroll.model.Payroll;

public class PayrollService {

    PayrollDAO dao = new PayrollDAO();

    public double calculateSalary(double basic,
                                  double allowance,
                                  double deduction,
                                  int daysPresent) {

        double perDay = basic / 30;

        double salary = perDay * daysPresent;

        double netSalary = salary + allowance - deduction;

        return netSalary;
    }

    public void generatePayroll(int empId,
                                String month,
                                double basic,
                                double allowance,
                                double deduction,
                                int daysPresent) {

        double netSalary = calculateSalary(
                basic,
                allowance,
                deduction,
                daysPresent
        );

        Payroll payroll = new Payroll(empId, month, netSalary);

        dao.savePayroll(payroll);
    }

}
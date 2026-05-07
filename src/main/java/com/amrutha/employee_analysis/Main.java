package com.amrutha.employee_analysis;

import com.amrutha.employee_analysis.model.Employee;
import com.amrutha.employee_analysis.service.EmployeeAnalyzer;
import com.amrutha.employee_analysis.util.CsvReader;

import java.util.Map;

public class Main {

    public static void main(String[] args) {

        String filePath =
                "src/main/resources/employees.csv";

        Map<Integer, Employee> employeeMap =
                CsvReader.readEmployees(filePath);

        EmployeeAnalyzer.analyze(employeeMap);
    }
}
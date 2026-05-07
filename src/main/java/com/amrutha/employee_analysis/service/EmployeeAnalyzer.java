package com.amrutha.employee_analysis.service;

import com.amrutha.employee_analysis.model.Employee;
import java.util.Map;

public class EmployeeAnalyzer {

    public static void analyze(Map<Integer, Employee> employeeMap) {

        for (Employee employee : employeeMap.values()) {

            checkManagerSalary(employee);

            checkReportingLine(employee, employeeMap);
        }
    }

    private static void checkManagerSalary(Employee manager) {

        if (manager.getSubordinates().isEmpty()) {
            return;
        }

        double totalSalary = 0;

        for (Employee subordinate : manager.getSubordinates()) {
            totalSalary += subordinate.getSalary();
        }

        double averageSalary =
                totalSalary / manager.getSubordinates().size();

        double minimumSalary = averageSalary * 1.2;

        double maximumSalary = averageSalary * 1.5;

        if (manager.getSalary() < minimumSalary) {

            System.out.println(
                    manager.getFirstName()
                    + " earns LESS by "
                    + (minimumSalary - manager.getSalary())
            );
        }

        if (manager.getSalary() > maximumSalary) {

            System.out.println(
                    manager.getFirstName()
                    + " earns MORE by "
                    + (manager.getSalary() - maximumSalary)
            );
        }
    }

    private static void checkReportingLine(Employee employee,
                                           Map<Integer, Employee> employeeMap) {

        int managerCount = 0;

        Integer managerId = employee.getManagerId();

        while (managerId != null) {

            managerCount++;

            Employee manager = employeeMap.get(managerId);

            if (manager == null) {
                break;
            }

            managerId = manager.getManagerId();
        }

        if (managerCount > 4) {

            System.out.println(
                    employee.getFirstName()
                    + " has too long reporting line by "
                    + (managerCount - 4)
            );
        }
    }
}
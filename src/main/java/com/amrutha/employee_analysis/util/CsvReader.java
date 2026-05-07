package com.amrutha.employee_analysis.util;

import com.amrutha.employee_analysis.model.Employee;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

public class CsvReader {

    public static Map<Integer, Employee> readEmployees(String filePath) {

        Map<Integer, Employee> employeeMap = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;

            br.readLine();

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String firstName = data[1];
                String lastName = data[2];
                double salary = Double.parseDouble(data[3]);

                Integer managerId = null;

                if (data.length > 4 && !data[4].isEmpty()) {
                    managerId = Integer.parseInt(data[4]);
                }

                Employee employee = new Employee(
                        id,
                        firstName,
                        lastName,
                        salary,
                        managerId
                );

                employeeMap.put(id, employee);
            }

            for (Employee employee : employeeMap.values()) {

                Integer managerId = employee.getManagerId();

                if (managerId != null) {

                    Employee manager = employeeMap.get(managerId);

                    if (manager != null) {
                        manager.addSubordinate(employee);
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return employeeMap;
    }
}
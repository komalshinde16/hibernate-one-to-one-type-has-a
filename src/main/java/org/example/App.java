package org.example;

import dao.EmployeeDao;
import model.Address;
import model.Employee;

public class App {
    public static void main(String[] args) {
        Address address = new Address();

        address.setCity("London");
        address.setCountry("United States");
        address.setState("United States");
        address.setStreet("London");

        Employee employee = new Employee();
        employee.setName("KOMAL");
        employee.setSalary(45000);
        employee.setAddress(address);

        EmployeeDao eDao = new EmployeeDao();
        eDao.addEmployee(employee);
    }
}


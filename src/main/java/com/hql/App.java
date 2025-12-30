package com.hql;

import java.util.Scanner;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class App {
    public static void main(String[] args) {
        EntityManagerFactory factory = Persistence.createEntityManagerFactory("keerthi");
        EntityManager em = factory.createEntityManager();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- Employee Management System ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employee by ID");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    // Add Employee
                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Employee Salary: ");
                    double salary;
                    try {
                        salary = Double.parseDouble(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid salary. Operation aborted.");
                        break;
                    }

                    System.out.print("Enter Employee Address: ");
                    String address = sc.nextLine();

                    Employee newEmp = new Employee();
                    newEmp.setEmpname(name);
                    newEmp.setEmpsal(salary);
                    newEmp.setEmpadd(address);

                    em.getTransaction().begin();
                    em.persist(newEmp);
                    em.getTransaction().commit();
                    System.out.println("Employee Added Successfully!");
                    break;

                case 2:
                    // View Employee by ID
                    System.out.print("Enter Employee ID to view: ");
                    int viewId;
                    try {
                        viewId = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID.");
                        break;
                    }

                    Employee viewEmp = em.find(Employee.class, viewId);
                    if (viewEmp != null) {
                        System.out.println("Employee Details: " + viewEmp);
                    } else {
                        System.out.println("Employee not found with ID: " + viewId);
                    }
                    break;

                case 3:
                    // Update Employee
                    System.out.print("Enter Employee ID to update: ");
                    int updateId;
                    try {
                        updateId = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID.");
                        break;
                    }

                    Employee updateEmp = em.find(Employee.class, updateId);

                    if (updateEmp != null) {
                        System.out.println("Current Details: " + updateEmp);

                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine();

                        System.out.print("Enter New Salary: ");
                        double newSalary;
                        try {
                            newSalary = Double.parseDouble(sc.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid salary. Update aborted.");
                            break;
                        }

                        System.out.print("Enter New Address: ");
                        String newAddress = sc.nextLine();

                        em.getTransaction().begin();
                        updateEmp.setEmpname(newName);
                        updateEmp.setEmpsal(newSalary);
                        updateEmp.setEmpadd(newAddress);
                        em.getTransaction().commit();
                        System.out.println("Employee Updated Successfully!");
                    } else {
                        System.out.println("Employee not found with ID: " + updateId);
                    }
                    break;

                case 4:
                    // Delete Employee
                    System.out.print("Enter Employee ID to delete: ");
                    int deleteId;
                    try {
                        deleteId = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID.");
                        break;
                    }

                    Employee deleteEmp = em.find(Employee.class, deleteId);

                    if (deleteEmp != null) {
                        em.getTransaction().begin();
                        em.remove(deleteEmp);
                        em.getTransaction().commit();
                        System.out.println("Employee Deleted Successfully!");
                    } else {
                        System.out.println("Employee not found with ID: " + deleteId);
                    }
                    break;

                case 5:
                    // Exit
                    running = false;
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        em.close();
        factory.close();
        sc.close();
    }
}

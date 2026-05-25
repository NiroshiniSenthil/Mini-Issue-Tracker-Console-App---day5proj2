package com.day5proj2;

import java.util.List;
import java.util.Scanner;

import com.day5proj2.dao.BugDAO;
import com.day5proj2.models.Bug;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BugDAO dao = new BugDAO();

        while (true) {

            System.out.println("\n===== MINI ISSUE TRACKER =====");

            System.out.println("1. Add Bug");
            System.out.println("2. View All Bugs");
            System.out.println("3. Update Bug Status");
            System.out.println("4. Delete Bug");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter description: ");
                    String description = sc.nextLine();

                    System.out.print("Enter status: ");
                    String status = sc.nextLine();

                    Bug bug = new Bug(title, description, status);

                    dao.addBug(bug);

                    break;

                case 2:

                    List<Bug> bugs = dao.getAllBugs();

                    if (bugs.isEmpty()) {
                        System.out.println("No bugs found");
                    } else {
                        for (Bug b : bugs) {
                            System.out.println(b);
                        }
                    }

                    break;

                case 3:

                    System.out.print("Enter Bug ID: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter new status: ");
                    String newStatus = sc.nextLine();

                    dao.updateBugStatus(updateId, newStatus);

                    break;

                case 4:

                    System.out.print("Enter Bug ID to delete: ");

                    int deleteId = sc.nextInt();

                    dao.deleteBug(deleteId);

                    break;

                case 5:

                    System.out.println("Exiting application");

                    sc.close();

                    System.exit(0);

                default:

                    System.out.println("Invalid choice");
            }
        }
    }
}
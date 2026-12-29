package studentmanagement;

import java.util.Scanner;
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        manager.loadFromFile();

        ScheduledExecutorService executor =
                Executors.newSingleThreadScheduledExecutor();

        executor.scheduleAtFixedRate(
                new AutoSaveTask(manager), 30, 30, TimeUnit.SECONDS);

        boolean running = true;

        while (running) {
            try {
                System.out.println("\\n===== STUDENT MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Search Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Save Records");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");

                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Enter ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Course: ");
                        String course = sc.nextLine();

                        System.out.print("Enter Marks: ");
                        double marks = Double.parseDouble(sc.nextLine());

                        if (id <= 0 || age <= 0 || marks < 0 || marks > 100
                                || name.trim().isEmpty() || course.trim().isEmpty()) {
                            System.out.println("Invalid student details!");
                            break;
                        }

                        manager.addStudent(new Student(id, name, age, course, marks));
                        break;

                    case 2:
                        manager.viewStudents();
                        break;

                    case 3:
                        System.out.print("Enter Student ID: ");
                        manager.searchStudent(Integer.parseInt(sc.nextLine()));
                        break;

                    case 4:
                        System.out.print("Enter Student ID: ");
                        manager.deleteStudent(Integer.parseInt(sc.nextLine()));
                        break;

                    case 5:
                        manager.saveToFile();
                        break;

                    case 6:
                        manager.saveToFile();
                        running = false;
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter valid numeric input!");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        executor.shutdownNow();
        sc.close();
    }
}

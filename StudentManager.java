package studentmanagement;

import java.io.*;
import java.util.*;

public class StudentManager implements StudentOperations {
    private final Map<Integer, Student> students = new HashMap<>();
    private static final String FILE_NAME = "students.txt";

    @Override
    public synchronized void addStudent(Student student) {
        if (students.containsKey(student.getId())) {
            System.out.println("Student ID already exists!");
            return;
        }
        students.put(student.getId(), student);
        System.out.println("Student added successfully!");
    }

    @Override
    public synchronized void viewStudents() {
        ArrayList<Student> list = new ArrayList<>(students.values());
        if (list.isEmpty()) {
            System.out.println("No students found!");
            return;
        }
        for (Student student : list) {
            student.displayDetails();
        }
    }

    @Override
    public synchronized void searchStudent(int id) {
        Student student = students.get(id);
        if (student == null) {
            try {
                throw new StudentNotFoundException("Student not found!");
            } catch (StudentNotFoundException e) {
                System.out.println(e.getMessage());
                return;
            }
        }
        student.displayDetails();
    }

    @Override
    public synchronized void deleteStudent(int id) {
        if (students.remove(id) != null) {
            System.out.println("Student deleted!");
        } else {
            System.out.println("Student not found!");
        }
    }

    public synchronized void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student student : students.values()) {
                String record = student.getId() + "|" +
                        student.getName() + "|" +
                        student.getAge() + "|" +
                        student.getCourse() + "|" +
                        student.getMarks();
                writer.write(record);
                writer.newLine();
            }
            System.out.println("Records saved successfully!");
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }

    public synchronized void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\\\|", -1);
                if (data.length != 5) {
                    System.out.println("Skipping invalid record: " + line);
                    continue;
                }

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                int age = Integer.parseInt(data[2]);
                String course = data[3];
                double marks = Double.parseDouble(data[4]);

                students.put(id, new Student(id, name, age, course, marks));
            }
            System.out.println("Records loaded successfully!");
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading records: " + e.getMessage());
        }
    }
}

class StudentNotFoundException extends Exception {
    public StudentNotFoundException(String message) {
        super(message);
    }
}

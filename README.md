Student Management System
A console-based Student Management System developed using Core Java.
This project demonstrates constructors, object-oriented programming
(OOP), exception handling, multithreading, collections, and file
handling.
1. Project Overview
The application allows users to: - Add a student - View all students -
Search for a student by ID - Delete a student - Save student records to
a text file - Load saved records when the application starts

A background thread automatically saves records every 30 seconds.
2. Technologies Used
- Programming Language: Java
- JDK: Java 17 or later
- IDE: Eclipse, IntelliJ IDEA, or Visual Studio Code
- Storage: Text file (students.txt)
- Java APIs: Collections, I/O, and Concurrency
3. Java Concepts Covered
  Concept                             Implementation
  Constructors                        Initialize Person and Student
objects

  Encapsulation                       Private fields and getter methods

  Inheritance                         Student extends Person

  Abstraction                         Person is an abstract class

  Polymorphism                        Student overrides
displayDetails()

  Interface                           StudentOperations defines student
operations

  Exception handling                  Handles invalid input, file errors,
and missing students

  Custom exception                    StudentNotFoundException

  Multithreading                      AutoSaveTask implements
Runnable

  Collections                         HashMap stores students;
ArrayList is used to display them

  File handling                       BufferedReader and
BufferedWriter read and write
records
Synchronization                     Synchronized manager methods
protect shared data
4. Project Structure
StudentManagementSystem/
|-- README.md
|-- src/
    |-- studentmanagement/
        |-- Person.java
        |-- Student.java
        |-- StudentOperations.java
        |-- StudentManager.java
        |-- AutoSaveTask.java
        |-- Main.java
Class Responsibilities
- Person.java: Abstract parent class containing common details
  such as name and age.
- Student.java: Represents a student and extends Person.
- StudentOperations.java: Interface defining add, view, search,
  and delete operations.
- StudentManager.java: Implements student operations and manages
  collections and file storage.
- AutoSaveTask.java: Defines the background task that saves
  records automatically.
- Main.java: Contains the menu-driven application and user
  interaction.
5. How to Run the Project
Option A: Run in Eclipse
1. Extract StudentManagementSystem.zip.
2. Open Eclipse.
3. Select File → Import → Existing Projects into Workspace.
4. Browse to the extracted project folder.
5. If Eclipse does not recognize it as an existing project, create a
   Java project named StudentManagementSystem and copy the src
   folder into it.
6. Confirm that the source files are in the studentmanagement
   package.
7. Open Main.java.
8. Right-click and select Run As → Java Application.
Option B: Run from the Terminal
Open a terminal in the extracted project folder and compile:
javac -d out src/studentmanagement/*.java
Run the application:
java -cp out studentmanagement.Main
Make sure JDK 17 or later is installed and configured.
6. Application Menu
When the application starts, it displays:
===== STUDENT MANAGEMENT SYSTEM =====

1. Add Student
2. View Students
3. Search Student
4. Delete Student
5. Save Records
6. Exit

Enter your choice:
Menu Options
- Add Student: Enter the student's ID, name, age, course, and
  marks. Duplicate IDs and invalid values are rejected.
- View Students: Displays all records currently stored in the
  application.
- Search Student: Finds a student using their unique ID.
- Delete Student: Removes a student using their ID.
- Save Records: Writes the current records to students.txt.
- Exit: Saves the records and closes the application.
7. File Handling
The application uses students.txt to store student information.

Example record:
101|Madhuri|22|Java|90.0
- BufferedWriter writes student records to the file.
- BufferedReader reads saved records.
- Existing records are loaded when the application starts.
- Records are automatically saved every 30 seconds by a background
  task.
The file is created in the application's working directory when records
are saved.
8. Multithreading
The project uses Runnable and ScheduledExecutorService to run an
automatic save task in the background. The application can continue
accepting user input while the scheduled task saves records.
9. Exception Handling
The project handles common problems, including: - Invalid numeric
input - Student ID not found - Duplicate student ID - File read/write
errors - Invalid or incomplete records in the data file

A custom checked exception named StudentNotFoundException is used when
a requested student does not exist.
10. Possible Future Enhancements
- Add student update functionality.
- Add sorting by name, ID, or marks.
- Add additional validation for names and courses.
- Replace text-file storage with MySQL using JDBC.
- Add a graphical user interface using Java Swing or JavaFX.
- Add login and administrator access.
11. Project Information
- Project Name: Student Management System
- Language: Core Java
- Project Type: Console-based application

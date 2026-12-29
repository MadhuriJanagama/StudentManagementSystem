package studentmanagement;

public class Student extends Person {
    private int id;
    private String course;
    private double marks;

    public Student(int id, String name, int age, String course, double marks) {
        super(name, age);
        this.id = id;
        this.course = course;
        this.marks = marks;
    }

    public int getId() { return id; }
    public String getCourse() { return course; }
    public double getMarks() { return marks; }

    @Override
    public void displayDetails() {
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
        System.out.println("----------------------");
    }
}

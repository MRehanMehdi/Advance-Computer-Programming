import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private int rollNo;
    private String name;
    private int[] marks;

    public Student(int rollNo, String name, int[] marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public int[] getMarks() {
        return marks;
    }

    public void setMarks(int[] marks) {
        this.marks = marks;
    }

    public int getTotal() {
        return marks[0] + marks[1] + marks[2];
    }

    public double getAverage() {
        return (getTotal() / 3.0);
    }
}

public class StudentManagementSystem {
    private ArrayList<Student> students = new ArrayList<>();
    private Scanner input = new Scanner(System.in);

    private int findStudent(int rollNo) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getRollNo() == rollNo) {
                return i;
            }
        }
        return -1;
    }

    private int readInt(String msg) {
        System.out.print(msg);
        while (!input.hasNextInt()) {
            System.out.println("Please enter a valid number.");
            input.next();
            System.out.print(msg);
        }
        int val = input.nextInt();
        input.nextLine();
        return val;
    }

    private String readLine(String msg) {
        System.out.print(msg);
        String line = input.nextLine().trim();
        while (line.isEmpty()) {
            System.out.print("Input cannot be empty, enter again: ");
            line = input.nextLine().trim();
        }
        return line;
    }

    private int[] readMarks() {
        int[] m = new int[3];
        for (int i = 0; i < 3; i++) {
            int mark;
            do {
                mark = readInt("Enter marks for subject " + (i + 1) + " (0-100): ");
                if (mark < 0 || mark > 100) {
                    System.out.println("Marks should be between 0 and 100.");
                }
            } while (mark < 0 || mark > 100);
            m[i] = mark;
        }
        return m;
    }

    private void addStudent() {
        if (students.size() >= 50) {
            System.out.println("Maximum limit reached, cannot add more students.");
            return;
        }
        int roll = readInt("Enter roll no: ");
        if (findStudent(roll) != -1) {
            System.out.println("Student with this roll number already exists.");
            return;
        }
        String name = readLine("Enter name: ");
        int[] marks = readMarks();
        students.add(new Student(roll, name, marks));
        System.out.println("Student added successfully!");
    }

    private void updateMarks() {
        int roll = readInt("Enter roll no to update: ");
        int idx = findStudent(roll);
        if (idx == -1) {
            System.out.println("No student found with this roll number.");
            return;
        }
        int[] newMarks = readMarks();
        students.get(idx).setMarks(newMarks);
        System.out.println("Marks updated successfully!");
    }

    private void removeStudent() {
        int roll = readInt("Enter roll no to remove: ");
        int idx = findStudent(roll);
        if (idx == -1) {
            System.out.println("No student found.");
            return;
        }
        students.remove(idx);
        System.out.println("Student removed successfully.");
    }

    private void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }
        System.out.println("----------------------------------------------------------------------");
        System.out.printf("%-8s %-20s %-8s %-8s %-8s %-8s %-10s\n", "RollNo", "Name", "Sub1", "Sub2", "Sub3", "Total", "Average");
        System.out.println("----------------------------------------------------------------------");
        for (Student s : students) {
            int[] m = s.getMarks();
            System.out.printf("%-8d %-20s %-8d %-8d %-8d %-8d %-10.2f\n",
                    s.getRollNo(), s.getName(), m[0], m[1], m[2], s.getTotal(), s.getAverage());
        }
    }

    private void searchStudent() {
        int roll = readInt("Enter roll no to search: ");
        int idx = findStudent(roll);
        if (idx == -1) {
            System.out.println("Student not found.");
            return;
        }
        Student s = students.get(idx);
        int[] m = s.getMarks();
        System.out.println("Roll No: " + s.getRollNo());
        System.out.println("Name   : " + s.getName());
        System.out.println("Marks  : " + m[0] + ", " + m[1] + ", " + m[2]);
        System.out.println("Total  : " + s.getTotal());
        System.out.println("Average: " + String.format("%.2f", s.getAverage()));
    }

    private void highestScorer() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }
        Student top = students.get(0);
        for (Student s : students) {
            if (s.getTotal() > top.getTotal()) {
                top = s;
            }
        }
        System.out.println("Highest Scorer: " + top.getName() + " (Roll " + top.getRollNo() + ")");
        System.out.println("Total: " + top.getTotal() + ", Average: " + String.format("%.2f", top.getAverage()));
    }

    private void classAverage() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }
        double sum = 0;
        for (Student s : students) {
            sum += s.getAverage();
        }
        double avg = sum / students.size();
        System.out.println("Class average is: " + String.format("%.2f", avg));
    }

    private void exitProgram() {
        System.out.println("Total students: " + students.size());
        if (!students.isEmpty()) {
            classAverage();
        }
        System.out.println("Exiting program... Goodbye!");
    }

    public void run() {
        while (true) {
            System.out.println("\n--- Student Grade Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Update Marks");
            System.out.println("3. Remove Student");
            System.out.println("4. View All Students");
            System.out.println("5. Search Student");
            System.out.println("6. Highest Scorer");
            System.out.println("7. Class Average");
            System.out.println("8. Exit");

            int choice = readInt("Enter choice: ");

            switch (choice) {
                case 1: addStudent(); break;
                case 2: updateMarks(); break;
                case 3: removeStudent(); break;
                case 4: viewAllStudents(); break;
                case 5: searchStudent(); break;
                case 6: highestScorer(); break;
                case 7: classAverage(); break;
                case 8: exitProgram(); return;
                default: System.out.println("Invalid choice. Try again.");
            }
        }
    }

    public static void main(String[] args) {
        StudentManagementSystem obj = new StudentManagementSystem();
        obj.run();
    }
}

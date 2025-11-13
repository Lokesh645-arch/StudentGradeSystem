// ...existing code...
import java.io.*;
import java.util.*;

class Subject implements Serializable {
    String name;
    int mark;

    public Subject(String name, int mark) {
        this.name = name;
        this.mark = mark;
    }

    public String getGrade() {
        if (mark >= 90)
            return "A+";
        else if (mark >= 80)
            return "A";
        else if (mark >= 70)
            return "B";
        else if (mark >= 60)
            return "C";
        else if (mark >= 50)
            return "D";
        else
            return "F (Fail)";
    }

    public void display() {
        System.out.println(name + ": " + mark + " (" + getGrade() + ")");
    }
}

class Student implements Serializable {
    private String name;
    private ArrayList<Subject> subjects;

    public Student(String name, ArrayList<Subject> subjects) {
        this.name = name;
        this.subjects = subjects;
    }

    public String getName() {
        return name;
    }

    public double getAverage() {
        if (subjects == null || subjects.isEmpty()) return 0.0;
        int sum = 0;
        for (Subject s : subjects) {
            sum += s.mark;
        }
        return (double) sum / subjects.size();
    }

    public int getHighest() {
        if (subjects == null || subjects.isEmpty()) return 0;
        int high = Integer.MIN_VALUE;
        for (Subject s : subjects) {
            high = Math.max(high, s.mark);
        }
        return high;
    }

    public int getLowest() {
        if (subjects == null || subjects.isEmpty()) return 0;
        int low = Integer.MAX_VALUE;
        for (Subject s : subjects) {
            low = Math.min(low, s.mark);
        }
        return low;
    }

    public String getOverallGrade() {
        double avg = getAverage();
        if (avg >= 90)
            return "A+";
        else if (avg >= 80)
            return "A";
        else if (avg >= 70)
            return "B";
        else if (avg >= 60)
            return "C";
        else if (avg >= 50)
            return "D";
        else
            return "F (Fail)";
    }

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Subject-wise Grades:");
        for (Subject s : subjects) {
            s.display();
        }
        System.out.printf("Average: %.2f%n", getAverage());
        System.out.println("Highest Mark: " + getHighest());
        System.out.println("Lowest Mark: " + getLowest());
        System.out.println("Overall Grade: " + getOverallGrade());
        System.out.println("----------------------------------");
    }
}

public class StudentGradeTracker {
    private static final String FILE_NAME = "students.dat";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = loadStudents();

        while (true) {
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Save Data");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.println("⚠️ Please enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1:
                    addStudent(students, sc);
                    break;
                case 2:
                    viewStudents(students);
                    break;
                case 3:
                    saveStudents(students);
                    break;
                case 4:
                    saveStudents(students);
                    System.out.println("✅ Data saved. Exiting... Thank you!");
                    sc.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("❌ Invalid choice! Try again.");
            }
        }
    }

    private static void addStudent(ArrayList<Student> students, Scanner sc) {
        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("⚠️ Name cannot be empty.");
            return;
        }

        int n;
        while (true) {
            System.out.print("Enter number of subjects: ");
            try {
                n = Integer.parseInt(sc.nextLine().trim());
                if (n < 0) {
                    System.out.println("⚠️ Number of subjects cannot be negative.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Please enter a valid integer.");
            }
        }

        ArrayList<Subject> subjects = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String subName;
            while (true) {
                System.out.print("Enter subject name: ");
                subName = sc.nextLine().trim();
                if (!subName.isEmpty()) break;
                System.out.println("⚠️ Subject name cannot be empty.");
            }

            int mark;
            while (true) {
                System.out.print("Enter marks for " + subName + ": ");
                try {
                    mark = Integer.parseInt(sc.nextLine().trim());
                    if (mark < 0 || mark > 100) {
                        System.out.println("⚠️ Enter marks between 0 and 100.");
                        continue;
                    }
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("⚠️ Please enter a valid integer for marks.");
                }
            }

            subjects.add(new Subject(subName, mark));
        }

        students.add(new Student(name, subjects));
        System.out.println("✅ Student added successfully!");
    }

    private static void viewStudents(ArrayList<Student> students) {
        if (students.isEmpty()) {
            System.out.println("⚠️ No student records found!");
            return;
        }

        System.out.println("\n===== STUDENT REPORT =====");
        for (Student s : students) {
            s.displayDetails();
        }
    }

    private static void saveStudents(ArrayList<Student> students) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(students);
            System.out.println("💾 Data saved successfully!");
        } catch (IOException e) {
            System.out.println("❌ Error saving file: " + e.getMessage());
        }
    }

    private static ArrayList<Student> loadStudents() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (ArrayList<Student>) in.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("ℹ️ No existing data found. Starting fresh!");
        } catch (Exception e) {
            System.out.println("⚠️ Error loading data: " + e.getMessage());
        }
        return new ArrayList<>();
    }
}
package student;
import java.util.*;

public class StudentManagementSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Register Student");
            System.out.println("2. Display Student Records");
            System.out.println("3.Search Student by id");
            System.out.println("4. Exit Program");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter id: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // clear buffer

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    students.add(new Student(id, name, age));
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No students available.");
                    } else {
                        for (Student s : students) {
                            System.out.println("id: " + s.id+
                                               ", Name: " + s.name +
                                               ", Age: " + s.age);
                        }
                    }
                    break;
                case 3:
                    System.out.print("Enter Student id to search: ");
                    int searchid = sc.nextInt();
                    boolean found = false;

                    for (Student s : students) {
                        if (s.id == searchid) {
                            System.out.println("Student Found:");
                            System.out.println("id: " + s.id + ", Name: " + s.name + ", Age: " + s.age);
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    System.out.println("Thank you! Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Try again.");
                    sc.close();
            }
        }
    }
}

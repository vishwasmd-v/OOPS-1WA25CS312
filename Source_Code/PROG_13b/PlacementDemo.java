import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;

class Student {
    String usn;
    String name;
    String branch;
    double cgpa;

    Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    void display() {
        System.out.println("USN: " + usn + " | Name: " + name
                + " | Branch: " + branch + " | CGPA: " + cgpa);
    }
}

public class PlacementDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Student> list = new ArrayList<>();
        HashMap<String, Student> map = new HashMap<>();

        int choice;
        do {
            System.out.println("\n--- Placement Registration ---");
            System.out.println("1. Register student");
            System.out.println("2. Search by USN");
            System.out.println("3. Remove student");
            System.out.println("4. Display all students");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter USN: ");
                    String usn = sc.nextLine();

                    if (map.containsKey(usn)) {
                        System.out.println("Student already registered.");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine();
                    System.out.print("Enter CGPA: ");
                    double cgpa = sc.nextDouble();
                    sc.nextLine();

                    Student s = new Student(usn, name, branch, cgpa);
                    list.add(s);
                    map.put(usn, s);
                    System.out.println("Student registered.");
                    break;

                case 2:
                    System.out.print("Enter USN to search: ");
                    String searchUsn = sc.nextLine();

                    Student found = map.get(searchUsn);
                    if (found != null) {
                        System.out.println("Student found:");
                        found.display();
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter USN to remove: ");
                    String removeUsn = sc.nextLine();

                    Student removed = map.remove(removeUsn);
                    if (removed != null) {
                        list.remove(removed);
                        System.out.println("Student removed.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    if (list.isEmpty()) {
                        System.out.println("No students registered.");
                    } else {
                        System.out.println("Registered Students:");
                        Iterator<Student> it = list.iterator();
                        while (it.hasNext()) {
                            Student st = it.next();
                            st.display();
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }
}

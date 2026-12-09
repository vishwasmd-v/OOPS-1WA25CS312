import java.util.Scanner;

class Student {
    String usn;
    String name;

    void accept(Scanner sc) {
        System.out.print("Enter USN: ");
        usn = sc.nextLine();

        System.out.print("Enter Name: ");
        name = sc.nextLine();
    }

    void display() {
        System.out.println("USN  : " + usn);
        System.out.println("Name : " + name);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();

        System.out.println("--- Enter details of Student 1 ---");
        s1.accept(sc);

        System.out.println("--- Enter details of Student 2 ---");
        s2.accept(sc);

        System.out.println("--- Enter details of Student 3 ---");
        s3.accept(sc);

        System.out.println("\n--- Student Details ---");
        s1.display();
        System.out.println();
        s2.display();
        System.out.println();
        s3.display();

        sc.close();
    }
}

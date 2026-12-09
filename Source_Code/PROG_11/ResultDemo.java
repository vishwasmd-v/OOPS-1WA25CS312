import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    String usn;
    String name;
    Integer marks;          // wrapper object
    Result resultStatus;

    Student(String usn, String name, Integer marks) {
        this.usn = usn;
        this.name = name;
        this.marks = marks;
        findResult();
    }

    void findResult() {
        int m = marks;      // unboxing: Integer to int

        if (m == -1) {
            resultStatus = Result.ABSENT;
        } else if (m >= 40) {
            resultStatus = Result.PASS;
        } else {
            resultStatus = Result.FAIL;
        }
    }

    void display() {
        System.out.println("USN    : " + usn);
        System.out.println("Name   : " + name);
        System.out.println("Marks  : " + marks);
        System.out.println("Result : " + resultStatus);
    }
}

public class ResultDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many students? ");
        int n = sc.nextInt();
        sc.nextLine();

        Integer total = 0;   // wrapper object to add marks

        for (int i = 1; i <= n; i++) {
            System.out.println("\n--- Student " + i + " ---");

            System.out.print("Enter USN: ");
            String usn = sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Marks (-1 for absent): ");
            int m = sc.nextInt();
            sc.nextLine();

            Integer marks = m;   // autoboxing: int to Integer

            Student s = new Student(usn, name, marks);
            s.display();

            if (marks != -1) {
                total = total + marks;   // unboxing and autoboxing
            }
        }

        System.out.println("\nTotal marks of present students: " + total);

        sc.close();
    }
}

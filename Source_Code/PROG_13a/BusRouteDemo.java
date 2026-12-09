import java.util.LinkedList;
import java.util.Scanner;

public class BusRouteDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> stops = new LinkedList<>();

        int choice;
        do {
            System.out.println("\n--- Bus Route Management ---");
            System.out.println("1. Add stop at beginning");
            System.out.println("2. Add stop at end");
            System.out.println("3. Add stop at position");
            System.out.println("4. Remove stop by name");
            System.out.println("5. Remove stop by position");
            System.out.println("6. Search stop");
            System.out.println("7. Display stops");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter stop name: ");
                    stops.addFirst(sc.nextLine());
                    System.out.println("Stop added at beginning.");
                    break;

                case 2:
                    System.out.print("Enter stop name: ");
                    stops.addLast(sc.nextLine());
                    System.out.println("Stop added at end.");
                    break;

                case 3:
                    System.out.print("Enter stop name: ");
                    String stop = sc.nextLine();

                    System.out.print("Enter position (1 to "
                            + (stops.size() + 1) + "): ");
                    int pos = sc.nextInt();
                    sc.nextLine();

                    if (pos >= 1 && pos <= stops.size() + 1) {
                        stops.add(pos - 1, stop);
                        System.out.println("Stop added.");
                    } else {
                        System.out.println("Invalid position!");
                    }
                    break;

                case 4:
                    System.out.print("Enter stop name to remove: ");
                    String name = sc.nextLine();

                    if (stops.remove(name)) {
                        System.out.println("Stop removed.");
                    } else {
                        System.out.println("Stop not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter position to remove: ");
                    int removePos = sc.nextInt();
                    sc.nextLine();

                    if (removePos >= 1 && removePos <= stops.size()) {
                        stops.remove(removePos - 1);
                        System.out.println("Stop removed.");
                    } else {
                        System.out.println("Invalid position!");
                    }
                    break;

                case 6:
                    System.out.print("Enter stop to search: ");
                    String search = sc.nextLine();

                    if (stops.contains(search)) {
                        System.out.println("Stop found.");
                    } else {
                        System.out.println("Stop not found.");
                    }
                    break;

                case 7:
                    if (stops.isEmpty()) {
                        System.out.println("No bus stops in the route.");
                    } else {
                        System.out.println("Bus Stops: " + stops);
                    }
                    break;

                case 8:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 8);

        sc.close();
    }
}

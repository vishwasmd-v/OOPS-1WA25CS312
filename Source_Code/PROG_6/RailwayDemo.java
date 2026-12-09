import java.util.InputMismatchException;
import java.util.Scanner;

// Custom exception
class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    boolean[] seats = new boolean[10];   // 10 seats, false means free

    void reserveSeat(int seatNo) throws SeatAlreadyBookedException {
        // seatNo 0 or 11 or more gives ArrayIndexOutOfBoundsException
        if (seats[seatNo - 1] == true) {
            throw new SeatAlreadyBookedException(
                    "Seat " + seatNo + " is already booked.");
        }
        seats[seatNo - 1] = true;
        System.out.println("Seat " + seatNo + " booked successfully.");
    }
}

public class RailwayDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter seat number (1 to 10): ");

            try {
                int seat = sc.nextInt();
                r.reserveSeat(seat);
            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter numbers only.");
                sc.nextLine();   // remove the wrong input
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Error: Invalid seat number. Choose 1 to 10.");
            } catch (SeatAlreadyBookedException e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                System.out.println("Transaction completed.\n");
            }
        }

        sc.close();
    }
}

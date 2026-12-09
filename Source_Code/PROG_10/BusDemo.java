class BusReservation {
    boolean seatBooked = false;   // false means seat is free
    int bookingCount = 0;         // how many times the seat was booked

    // Without synchronization (race condition can happen)
    void bookSeat(String name) {
        if (seatBooked == false) {
            try {
                Thread.sleep(100);   // small delay, so threads overlap
            } catch (InterruptedException e) {
                System.out.println(e);
            }
            seatBooked = true;
            bookingCount++;
            System.out.println(name + " booked the seat.");
        } else {
            System.out.println(name + ": Seat is already booked.");
        }
    }

    // With synchronization (only one thread at a time)
    synchronized void safeBookSeat(String name) {
        if (seatBooked == false) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
            seatBooked = true;
            bookingCount++;
            System.out.println(name + " booked the seat.");
        } else {
            System.out.println(name + ": Seat is already booked.");
        }
    }
}

class Customer extends Thread {
    BusReservation bus;
    String name;
    boolean safe;

    Customer(BusReservation bus, String name, boolean safe) {
        this.bus = bus;
        this.name = name;
        this.safe = safe;
    }

    public void run() {
        if (safe) {
            bus.safeBookSeat(name);
        } else {
            bus.bookSeat(name);
        }
    }
}

public class BusDemo {
    public static void main(String[] args) throws InterruptedException {

        // Part 1: without synchronization
        System.out.println("--- Without Synchronization ---");
        BusReservation bus1 = new BusReservation();
        Customer c1 = new Customer(bus1, "Customer 1", false);
        Customer c2 = new Customer(bus1, "Customer 2", false);
        Customer c3 = new Customer(bus1, "Customer 3", false);

        c1.start();
        c2.start();
        c3.start();
        c1.join();
        c2.join();
        c3.join();
        System.out.println("Times seat was booked: " + bus1.bookingCount);

        // Part 2: with synchronization
        System.out.println("\n--- With Synchronization ---");
        BusReservation bus2 = new BusReservation();
        Customer c4 = new Customer(bus2, "Customer 1", true);
        Customer c5 = new Customer(bus2, "Customer 2", true);
        Customer c6 = new Customer(bus2, "Customer 3", true);

        c4.start();
        c5.start();
        c6.start();
        c4.join();
        c5.join();
        c6.join();
        System.out.println("Times seat was booked: " + bus2.bookingCount);
    }
}

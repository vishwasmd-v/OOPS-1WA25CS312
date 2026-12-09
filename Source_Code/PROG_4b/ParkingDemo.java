interface ParkingCharge {
    int calculateCharge();
    void displayParkingDetails();
}

class VehicleParking {
    String vehicleNumber;
    String vehicleType;
    int parkingHours;

    VehicleParking(String vehicleNumber, String vehicleType, int parkingHours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingHours = parkingHours;
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge {
    TwoWheeler(String number, int hours) {
        super(number, "Two Wheeler", hours);
    }

    public int calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 20;
        } else {
            return (2 * 20) + (parkingHours - 2) * 10;
        }
    }

    public void displayParkingDetails() {
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Vehicle Type   : " + vehicleType);
        System.out.println("Parking Hours  : " + parkingHours);
        System.out.println("Total Charge   : Rs. " + calculateCharge());
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge {
    FourWheeler(String number, int hours) {
        super(number, "Four Wheeler", hours);
    }

    public int calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 50;
        } else {
            return (2 * 50) + (parkingHours - 2) * 30;
        }
    }

    public void displayParkingDetails() {
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Vehicle Type   : " + vehicleType);
        System.out.println("Parking Hours  : " + parkingHours);
        System.out.println("Total Charge   : Rs. " + calculateCharge());
    }
}

public class ParkingDemo {
    public static void main(String[] args) {
        ParkingCharge p;   // interface reference

        p = new TwoWheeler("KA01AB1234", 5);
        System.out.println("--- Two Wheeler ---");
        p.displayParkingDetails();

        p = new FourWheeler("KA05CD5678", 4);
        System.out.println("\n--- Four Wheeler ---");
        p.displayParkingDetails();

        p = new TwoWheeler("KA03EF9012", 2);
        System.out.println("\n--- Two Wheeler ---");
        p.displayParkingDetails();
    }
}

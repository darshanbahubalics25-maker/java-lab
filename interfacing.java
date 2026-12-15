
import java.util.Scanner;

// Interface
interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}

// Base class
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

// TwoWheeler class
class TwoWheeler extends VehicleParking implements ParkingCharge {

    TwoWheeler(String number, int hours) {
        super(number, "Two Wheeler", hours);
    }

    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 20;
        } else {
            return (2 * 20) + ((parkingHours - 2) * 10);
        }
    }

    public void displayParkingDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Total Parking Charge: Rs." + calculateCharge());
    }
}

// FourWheeler class
class FourWheeler extends VehicleParking implements ParkingCharge {

    FourWheeler(String number, int hours) {
        super(number, "Four Wheeler", hours);
    }

    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 50;
        } else {
            return (2 * 50) + ((parkingHours - 2) * 30);
        }
    }

    public void displayParkingDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Total Parking Charge: Rs." + calculateCharge());
    }
}

// Main class
public class interfacing {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ParkingCharge p;

        // Two Wheeler details
        System.out.println("Enter Two Wheeler Details:");

        System.out.print("Enter Vehicle Number: ");
        String num1 = sc.nextLine();

        System.out.print("Enter Parking Hours: ");
        int h1 = sc.nextInt();

        TwoWheeler tw = new TwoWheeler(num1, h1);

        // Four Wheeler details
        sc.nextLine();

        System.out.println("\nEnter Four Wheeler Details:");

        System.out.print("Enter Vehicle Number: ");
        String num2 = sc.nextLine();

        System.out.print("Enter Parking Hours: ");
        int h2 = sc.nextInt();

        FourWheeler fw = new FourWheeler(num2, h2);

        // Runtime polymorphism
        System.out.println("\n----- Two Wheeler Parking Details -----");
        p = tw;
        p.displayParkingDetails();

        System.out.println("\n----- Four Wheeler Parking Details -----");
        p = fw;
        p.displayParkingDetails();

        sc.close();
    }
}

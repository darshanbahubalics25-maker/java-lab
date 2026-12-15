
// Bus Reservation System

class BusReservation {

    boolean seatAvailable = true;

    // Method without synchronization
    void bookSeat(String customerName) {

        if (seatAvailable) {
            System.out.println(customerName + " is trying to book the seat.");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            seatAvailable = false;

            System.out.println(customerName + " successfully booked the seat.");
        } else {
            System.out.println(customerName + " could not book the seat. Already booked!");
        }
    }

    // Synchronized method
    synchronized void bookSeatSync(String customerName) {

        if (seatAvailable) {
            System.out.println(customerName + " is trying to book the seat.");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            seatAvailable = false;

            System.out.println(customerName + " successfully booked the seat.");
        } else {
            System.out.println(customerName + " could not book the seat. Already booked!");
        }
    }
}

// Customer thread
class Customer extends Thread {

    BusReservation bus;
    String customerName;
    boolean useSync;

    Customer(BusReservation bus, String customerName, boolean useSync) {
        this.bus = bus;
        this.customerName = customerName;
        this.useSync = useSync;
    }

    public void run() {
        if (useSync) {
            bus.bookSeatSync(customerName);
        } else {
            bus.bookSeat(customerName);
        }
    }
}

// Main class
public class threadsandsync {

    public static void main(String[] args) {

        System.out.println("===== WITHOUT SYNCHRONIZATION =====");

        BusReservation bus1 = new BusReservation();

        Customer c1 = new Customer(bus1, "Customer 1", false);
        Customer c2 = new Customer(bus1, "Customer 2", false);

        c1.start();
        c2.start();

        try {
            c1.join();
            c2.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("\n===== WITH SYNCHRONIZATION =====");

        BusReservation bus2 = new BusReservation();

        Customer c3 = new Customer(bus2, "Customer 1", true);
        Customer c4 = new Customer(bus2, "Customer 2", true);

        c3.start();
        c4.start();

        try {
            c3.join();
            c4.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

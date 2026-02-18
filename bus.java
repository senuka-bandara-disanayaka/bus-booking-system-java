import java.util.*;

class Bus {
    int busId;
    String busName;
    int totalSeats;
    boolean[] seats;

    Bus(int busId, String busName, int totalSeats) {
        this.busId = busId;
        this.busName = busName;
        this.totalSeats = totalSeats;
        seats = new boolean[totalSeats];
    }

    void displaySeats() {
        System.out.println("Seat Status (X = Booked, O = Available)");
        for (int i = 0; i < totalSeats; i++) {
            if (seats[i])
                System.out.print("X ");
            else
                System.out.print("O ");
        }
        System.out.println();
    }
}

public class BusBookingSystem {

    static List<Bus> buses = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== BUS BOOKING MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Bus");
            System.out.println("2. View Buses");
            System.out.println("3. Book Seat");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addBus();
                    break;
                case 2:
                    viewBuses();
                    break;
                case 3:
                    bookSeat();
                    break;
                case 4:
                    System.out.println("Thank you!");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    static void addBus() {
        System.out.print("Enter Bus ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Bus Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Total Seats: ");
        int seats = sc.nextInt();

        buses.add(new Bus(id, name, seats));
        System.out.println("Bus Added Successfully!");
    }

    static void viewBuses() {
        if (buses.isEmpty()) {
            System.out.println("No buses available.");
            return;
        }

        for (Bus bus : buses) {
            System.out.println("Bus ID: " + bus.busId +
                    " | Name: " + bus.busName +
                    " | Seats: " + bus.totalSeats);
        }
    }

    static void bookSeat() {
        System.out.print("Enter Bus ID: ");
        int id = sc.nextInt();

        Bus selectedBus = null;

        for (Bus bus : buses) {
            if (bus.busId == id) {
                selectedBus = bus;
                break;
            }
        }

        if (selectedBus == null) {
            System.out.println("Bus not found!");
            return;
        }

        selectedBus.displaySeats();

        System.out.print("Enter Seat Number (1-" + selectedBus.totalSeats + "): ");
        int seatNumber = sc.nextInt();

        if (seatNumber < 1 || seatNumber > selectedBus.totalSeats) {
            System.out.println("Invalid Seat Number!");
            return;
        }

        if (selectedBus.seats[seatNumber - 1]) {
            System.out.println("Seat already booked!");
        } else {
            selectedBus.seats[seatNumber - 1] = true;
            System.out.println("Seat booked successfully!");
        }
    }
}

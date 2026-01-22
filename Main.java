import java.util.*;

class Bus {
    String numberPlate;
    String color;
    String route;
    String customerName;
    boolean availableStatus;
    int rate;

    public Bus(String numberPlate, String color, String route, String customerName, boolean availableStatus, int rate) {
        this.numberPlate = numberPlate;
        this.color = color;
        this.route = route;
        this.customerName = customerName;
        this.availableStatus = availableStatus;
        this.rate = rate;
    }

    public void displayDescription() {
        System.out.println("Number Plate: " + numberPlate);
        System.out.println("Color: " + color);
        System.out.println("Route: " + route);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Available: " + availableStatus);
        System.out.println("Rate: " + rate);
    }
}

class BusCompany {

    private ArrayList<Bus> busList = new ArrayList<>();

    public void addBus(Bus bus) {
        busList.add(bus);
        System.out.println("Bus added successfully.");
    }

    public void removeBus(int index) {
        if (index >= 0 && index < busList.size()) {
            busList.remove(index);
            System.out.println("Bus removed successfully.");
        } else {
            System.out.println("Error: Invalid index. Bus not removed.");
        }
    }

    public void displayAllBuses() {
        if (busList.isEmpty()) {
            System.out.println("No buses available.");
            return;
        }

        for (Bus bus : busList) {
            bus.displayDescription();
        }
    }

    public void displayBusesWithRateMoreThan500() {
        for (Bus bus : busList) {
            if (bus.rate > 500) {
                bus.displayDescription();
            }
        }
    }

    public void displayRedOrBlueBuses() {
        for (Bus bus : busList) {
            if (bus.color.equalsIgnoreCase("red") ||
                bus.color.equalsIgnoreCase("blue")) {
                bus.displayDescription();
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        BusCompany company = new BusCompany();

        Bus b1 = new Bus("ABC-123", "Red", "Route A", "Aadim", true, 600);
        Bus b2 = new Bus("XYZ-456", "Blue", "Route B", "Palpasa", false, 450);
        Bus b3 = new Bus("LMN-789", "Green", "Route C", "Shine", true, 700);

        company.addBus(b1);
        company.addBus(b2);
        company.addBus(b3);

        company.displayAllBuses();
        company.displayBusesWithRateMoreThan500();
        company.displayRedOrBlueBuses();
    }
}

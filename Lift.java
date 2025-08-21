import java.util.Scanner;

class Lift {
    private int currentFloor;
    private int maxFloor;
    private int minFloor;

    // Constructor
    public Lift(int minFloor, int maxFloor) {
        this.currentFloor = 0;  // Lift starts at Ground floor
        this.minFloor = minFloor;
        this.maxFloor = maxFloor;
    }

    // Method to move lift
    public void moveToFloor(int targetFloor) {
        if (targetFloor < minFloor || targetFloor > maxFloor) {
            System.out.println("Invalid floor! Please choose between " + minFloor + " and " + maxFloor);
            return;
        }

        System.out.println("Lift moving...");
        if (targetFloor > currentFloor) {
            for (int i = currentFloor + 1; i <= targetFloor; i++) {
                System.out.println("Lift at floor " + i);
            }
        } else if (targetFloor < currentFloor) {
            for (int i = currentFloor - 1; i >= targetFloor; i--) {
                System.out.println("Lift at floor " + i);
            }
        } else {
            System.out.println("Lift already at floor " + currentFloor);
        }
        currentFloor = targetFloor;
    }

    // Get current floor
    public int getCurrentFloor() {
        return currentFloor;
    }
}

public  LiftSimulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Lift lift = new Lift(0, 10); // Floors 0 to 10

        while (true) {
            System.out.println("\nLift is currently at floor: " + lift.getCurrentFloor());
            System.out.print("Enter floor number to go (0-10) or -1 to exit: ");
            int floor = sc.nextInt();

            if (floor == -1) {
                System.out.println("Exiting... Thank you!");
                break;
            }

            lift.moveToFloor(floor);
        }
        sc.close();
    }
}

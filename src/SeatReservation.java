import java.util.*;

public class SeatReservation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char[][] seats = {
                {'.','.','.','.','.','.','.'},
                {'.','.','.','.','.','.','.'},
                {'.','.','.','.','.','.','.'},
                {'.','.','.','.','.','.','.'},
                {'.','.','.','.','.','.','.'},
                {'.','.','.','.','.','.','.'},
                {'.','.','.','.','.','.','.'}
        };

        while (true) {
            System.out.println("Welcome to the Movie Theater Seat Reservation System\n");

            System.out.println("(1) Display seating chart");
            System.out.println("(2) Reserve a seat");
            System.out.println("(3) Cancel reservation");
            System.out.println("(4) Exit\n");

            System.out.print("> ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    displaySeatingChart(seats);
                    break;
                case 2:
                    reserveSeat(scanner, seats);
                    break;
                case 3:
                    cancelReservation(scanner, seats);
                    break;
                case 4:
                    System.out.println("Thank you for using the program!");
                    System.exit(0);
                default:
                    System.out.println("Invalid option. Try again.\n");
            }
        }
    }

    public static void displaySeatingChart(char[][] seats) {
        System.out.println("'.' = Available | '#' = Taken\n");
        System.out.println("  1 2 3 4 5 6 7");
        for (int i = 0; i < seats.length; i++) {
            System.out.print((i + 1) + " ");
            for (int j = 0; j < seats[i].length; j++) {
                System.out.print(seats[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void reserveSeat(Scanner scanner, char[][] seats) {
        scanner.nextLine(); //Buffer

        int freeRow = -1;
        int freeCol = -1;

        outerloop:
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                if (seats[i][j] == '.') {
                    freeRow = i;
                    freeCol = j;
                    break outerloop;
                }
            }
        }

        if (freeCol == -1) {
            System.out.println("No seats available, please cancel a reservation first.");
            return;
        }

        while (true) {
            displaySeatingChart(seats);
            System.out.println("Select a seat row");
            System.out.print("> ");
            int chosenRow = scanner.nextInt() - 1;

            System.out.println("Select a seat column");
            System.out.print("> ");
            int chosenCol = scanner.nextInt() - 1;

            if (seats[chosenRow][chosenCol] == '#') {
                System.out.println("This seat is taken. Please try again");
                System.out.printf("There's a free seat in row %d column %d", freeRow, freeCol);
            } else {
                seats[chosenRow][chosenCol] = '#';
                System.out.println("Seat reserved!");
                displaySeatingChart(seats);
                return;
            }

        }
    }

    public static void cancelReservation(Scanner scanner, char[][] seats) {
        scanner.nextLine(); //Buffer

        boolean flag = false;

        outerloop:
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                if (seats[i][j] == '#') {
                    flag = true;
                    break outerloop;
                }
            }
        }

        if (!flag) {
            System.out.println("No seats available, please reserve a seat first.");
            return;
        }

        while (true) {
            displaySeatingChart(seats);
            System.out.println("Select a seat row");
            System.out.print("> ");
            int chosenRow = scanner.nextInt() - 1;

            System.out.println("Select a seat column");
            System.out.print("> ");
            int chosenCol = scanner.nextInt() - 1;

            if (seats[chosenRow][chosenCol] == '.') {
                System.out.println("This seat isn't reserved. Please try again");
            } else {
                seats[chosenRow][chosenCol] = '.';
                System.out.println("Seat reservation canceled!");
                displaySeatingChart(seats);
                return;
            }
        }
    }
}

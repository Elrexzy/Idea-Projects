import java.util.Scanner;
public class AirlineReservationSystem {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        char[][] seats = new char[6][4];
        for (int row = 0; row < seats.length; row++){
            for (int column = 0; column < seats[row].length; column++){
                seats[row][column] = 'O';
            }
        }
       
        String menu = """
        ++++++++++++++++++++++++++++++++++++++++++++++++
                AIRLINE RESERVATION SYSTEM 
        ++++++++++++++++++++++++++++++++++++++++++++++++
                1. Display Seating Arrangement
                2. Reserve a Seat
                3. View Available Seats by Row
                4. View Available Seats by Column
                5. Check a Specific Row or Column
                6. Display Seat Statistics
                7. Cancel a Reservation
                8. Exit
                Choose an option:
                """;

        String choice;
        do {
            System.out.print(menu);
            choice = input.next();

            switch (choice){

                case "1":
                    displaySeats(seats);
                    break;

                case "2":
                    reserveSeat(seats, input);
                    break;

                case "3":
                    availableSeatsByRow(seats);
                    break;

                case "4":
                    availableSeatsByColumn(seats);
                    break;

                case "5":
                    //checkSpecificRowOrColumn(seats, input);
                    //break;

                case "6":
                    //displayStatistics(seats);
                    //break;

                case "7":
                    //cancelReservation(seats, input);
                    //break;

                case "8":
                    System.out.println(
                            "Thank you for using the Airline Reservation System!"
                    );
                    break;

                default:
                    System.out.println(
                            "Invalid option. Please choose 1-8."
                    );
          }

        } while (!choice.equalsIgnoreCase ("8"));

      
    }
     
    public static void displaySeats(char[][] seats){
        System.out.println("\nAIRCRAFT FRONT");
        System.out.println("       A   B       C   D");

        for (int row = 0; row < seats.length; row++){
            System.out.print("Row " + (row + 1) + "  ");
            for (int column = 0; column < seats[row].length; column++){         
                if (column == 2){
                    System.out.print("    ");
                }

            System.out.print(seats[row][column] + "   ");
            }

            System.out.println();
        }

            System.out.println("AIRCRAFT REAR");
    }

    public static void reserveSeat(char[][] seats, Scanner input) {
        System.out.print("Enter row number (1-6): ");
        int row = input.nextInt();

        System.out.print("Enter seat letter (A-D): ");
        char seat = Character.toUpperCase(input.next().charAt(0));

        int column = seat - 'A';

        if (row >= 1 && row <= 6 && column >= 0 && column < 4){
            if (seats[row - 1][column] == 'O'){
                seats[row - 1][column] = 'X';
                System.out.println(
                        "Seat " + row + seat + " has been reserved."
                );
                System.out.println("Updated Seating Arrangement:");
                displaySeats(seats);

            } else{
                System.out.println(
                        "Sorry, seat " + row + seat + " is already reserved."
                );
            }

        } else{
            System.out.println(
                    "Invalid selection. Enter a row from 1-6 and a seat from A-D."
            );
        }
    }

    public static void availableSeatsByRow(char[][] seats){
        for (int row = 0; row < seats.length; row++){
            int available = 0;
            for (int column = 0; column < seats[row].length; column++){
                if (seats[row][column] == 'O'){
                    available++;
                }
            }
            System.out.println(
                    "Row " + (row + 1) + ": " + available + " available seats"
            );
        }
    }

  

    
    public static void availableSeatsByColumn(char[][] seats){
        for (int column = 0; column < seats[0].length; column++){
            int available = 0;
            for (int row = 0; row < seats.length; row++){
                if (seats[row][column] == 'O'){
                    available++;
                }
            }

            System.out.println(
                    "Seat " + (char) ('A' + column)
                    + ": " + available + " available seats"
            );
        }
    }
}
   

import java.util.Scanner;

public class SevenSegment {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String answer;

        do {

            System.out.print("Enter an 8-bit binary value: ");
            String binary = input.nextLine();

            if (binary.length() != 8 ||
                !binary.matches("[01]{8}")) {

                System.out.println("Invalid input! Enter exactly 8 binary digits.");
                
            } else {

                char[][] display = new char[5][4];
                for (int index = 0; index < 5; index++) {
                    for (int count = 0; count < 4; count++) {
                        display[index][count] = ' ';
                    }
                }
               
                if (binary.charAt(7) == '1') {
                    for (int count = 0; count < 4; count++) {
                        display[0][count] = '#';
                    }
                }

                if (binary.charAt(6) == '1') {
                    display[1][3] = '#';
                }
              
                if (binary.charAt(5) == '1') {
                    display[3][3] = '#';
                }

             
                if (binary.charAt(4) == '1') {
                    for (int count = 0; count < 4; count++) {
                        display[4][count] = '#';
                    }
                }

                if (binary.charAt(3) == '1') {
                    display[3][0] = '#';
                }

            
                if (binary.charAt(2) == '1') {
                    display[1][0] = '#';
                }

               
                if (binary.charAt(1) == '1') {
                    for (int count = 0; count < 4; count++) {
                        display[2][count] = '#';
                    }
                }

                
                System.out.println("\nSeven-Segment Display:");

                for (int index = 0; index < 5; index++) {
                    for (int count = 0; count < 4; count++) {
                        System.out.print(display[index][j]count]);
                    }
                    System.out.println();
                }
            }

            System.out.print("\nConvert another value? (Y/N): ");
            answer = input.nextLine();

        } while (answer.equalsIgnoreCase("Y"));

        System.out.println("Converter closed.");

       
    }
}

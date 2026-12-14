import java.util.Scanner;
public class AsciiArtRenderer {

    public static void main(String[] args) {
    
        Scanner input = new Scanner(System.in);
        System.out.println("Enter drawing character:");
        char character = input.next().charAt(0);
        
        char[][] arrayPoint = new char[9][9];

        for (int row = 0; row < arrayPoint.length; row++) {
            for (int column = 0; column < arrayPoint[row].length; column++) {
                arrayPoint[row][column] = ' ';
            }
        }

        arrayPoint[0][4] = character;

        arrayPoint[1][3] = character;
        arrayPoint[1][4] = character;
        arrayPoint[1][5] = character;

        arrayPoint[2][2] = character;
        arrayPoint[2][3] = character;
        arrayPoint[2][4] = character;
        arrayPoint[2][5] = character;
        arrayPoint[2][6] = character;

        arrayPoint[3][1] = character;
        arrayPoint[3][2] = character;
        arrayPoint[3][3] = character;
        arrayPoint[3][4] = character;
        arrayPoint[3][5] = character;
        arrayPoint[3][6] = character;
        arrayPoint[3][7] = character;

        arrayPoint[4][0] = character;
        arrayPoint[4][1] = character;
        arrayPoint[4][2] = character;
        arrayPoint[4][3] = character;
        arrayPoint[4][4] = character;
        arrayPoint[4][5] = character;
        arrayPoint[4][6] = character;
        arrayPoint[4][7] = character;
        arrayPoint[4][8] = character;

        arrayPoint[5][1] = character;
        arrayPoint[5][2] = character;
        arrayPoint[5][3] = character;
        arrayPoint[5][4] = character;
        arrayPoint[5][5] = character;
        arrayPoint[5][6] = character;
        arrayPoint[5][7] = character;

        arrayPoint[6][2] = character;
        arrayPoint[6][3] = character;
        arrayPoint[6][4] = character;
        arrayPoint[6][5] = character;
        arrayPoint[6][6] = character;

        arrayPoint[7][3] = character;
        arrayPoint[7][4] = character;
        arrayPoint[7][5] = character;

        arrayPoint[8][4] = character;

        for (int row = 0; row < arrayPoint.length; row++) {
            for (int column = 0; column < arrayPoint[row].length; column++) {
                System.out.print(arrayPoint[row][column]);
            }
            System.out.println();
        }
    }
}

import java.util.Scanner;
public class MiniParkingSlot{
    public static void main(String[] args){
      Scanner input = new Scanner(System.in);
    
    
        char slots [][] = new char[4][5];

        for (int index = 0; index < slots.length; index++){
            for (int count = 0; count < slots[index].length; count++){
                slots[index][count] = '0';
            }
        }
        
        String menu = """
          +++++++++++++++++++++++++++++++++++++++++++
                  MINI PARKING LOT
          +++++++++++++++++++++++++++++++++++++++++++
                1. Display parking space
                2. Available slots 
                3. Monitor when a car leaves
                4. Available slots by Column
                5. Available slots by row
                6. Exit 
                Choose an option:
                """;
          System.out.print(menu);
    
        

        System.out.println("Available Slots");

        for (int index = 0; index < slots.length; index++){
            for (int count = 0; count < slots[index].length; count++){
                System.out.print(slots[index][count] + "  ");
            }
            System.out.println();
        }

      
        System.out.print("They are four parking rows available pick a slot number from 1 to 4 to select your preffered row : ");
        int row = input.nextInt();

        System.out.print("They are five parking columns available pick a slot number from 1 to 5 to select your preffered column: ");
        int slot = input.nextInt();

      
        if(row >= 1 && row <= 4){
          if(slot >= 1 && slot <= 5){

            if (slots[row - 1][slot - 1] == '0'){
            
                slots[row - 1][slot - 1] = '1';

                System.out.println("Updated Seating Arrangement:");

                for (int index = 0; index < slots.length; index++){
                    for (int count = 0; count < slots[index].length; count++){
                        System.out.print(slots[index][count] + "  ");
                    }
                    System.out.println();
                }

            } else{
                System.out.println("Sorry, this space is already occupied.");
            }

        } else{
            System.out.println("Invalid selection. Please enter a valid row (1-4) and seat (1-5).");
        }

       
    }
}
}

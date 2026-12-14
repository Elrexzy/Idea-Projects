import java.util.Scanner;

public class ContactManagement {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] names = {"Ada Okafor", "Chidi Eze", "Amaka Bello"};

        String[] phones = {"08031234567", "08059876543", "08123456789"};

        String[] emails = {"ada@example.com", "chidi@example.com", "amaka@example.com"};

        System.out.println("====================================");
        System.out.println("          CONTACT LIST");
        System.out.println("====================================");

        for (int index = 0; index < names.length; index++) {

            System.out.println((index + 1) + ". " + names[index]);
            System.out.println("Phone: " + phones[index]);
            System.out.println("Email: " + emails[index]);

            System.out.println("------------------------------------");
        }

    }
}

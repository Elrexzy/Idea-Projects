import java.util.Scanner;

public class MainApplication {

    private Diary diary;

    public static void main(String[] args) {

        MainApplication application = new MainApplication();

        application.start();
    }

    public void start() {

        Scanner input = new Scanner(System.in);

        System.out.println("WELCOME TO YOUR DIARY");

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Create password: ");
        String password = input.nextLine();

        diary = new Diary(username, password);

        System.out.println("\nDiary created successfully!");

        while (diary.isLocked()) {

            System.out.print("Enter password to unlock diary: ");
            String enteredPassword = input.nextLine();

            try {
                diary.unlockDiary(enteredPassword);
                System.out.println("Diary unlocked successfully!");

            } catch (IllegalArgumentException exception) {
                System.out.println(exception.getMessage());
            }
        }

        boolean running = true;

        while (running) {

            String dairyApp = """
            <<<<< Welcome to Diary Application >>>>>

                1. Create Diary
                2. Login to Diary
                3. Find Diary
                4. Delete Diary
                5. Exit
        """;

            System.out.print("Choose an option: ");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter entry ID: ");
                    int id = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter title: ");
                    String title = input.nextLine();

                    System.out.print("Enter body: ");
                    String body = input.nextLine();

                    diary.createEntry(title, body);

                    System.out.println("Entry created successfully!");
                    break;

                case 2:
                    System.out.print("Enter entry ID: ");
                    int searchId = input.nextInt();
                    input.nextLine();

                    Entry entry = diary.findEntryById(searchId);

                    if (entry != null) {
                        System.out.println("Title: " + entry.getTitle());
                        System.out.println("Body: " + entry.getBody());
                    } else {
                        System.out.println("Entry not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter entry ID: ");
                    int updateId = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter new title: ");
                    String newTitle = input.nextLine();

                    System.out.print("Enter new body: ");
                    String newBody = input.nextLine();

                    diary.updateEntry(updateId, newTitle, newBody);

                    System.out.println("Entry updated!");
                    break;

                case 4:
                    System.out.print("Enter entry ID: ");
                    int deleteId = input.nextInt();
                    input.nextLine();

                    diary.deleteEntry(deleteId);

                    System.out.println("Entry deleted!");
                    break;

                case 5:
                    diary.lockDiary();

                    System.out.println("Diary locked successfully!");

                    while (diary.isLocked()) {

                        System.out.print("Enter password to unlock: ");
                        String unlockPassword = input.nextLine();

                        try {
                            diary.unlockDiary(unlockPassword);
                            System.out.println("Diary unlocked!");
                        } catch (IllegalArgumentException exception) {
                            System.out.println(exception.getMessage());
                        }
                    }
                    break;

                case 6:
                    diary.lockDiary();
                    running = false;

                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }

    }
}



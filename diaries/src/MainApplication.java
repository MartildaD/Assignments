
import java.util.Scanner;

public class MainApplication {

    private Diary diary;

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("WELCOME TO MY DIARY APPLICATION");

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        MainApplication app = new MainApplication();

        app.diary = new Diary(username, password);

        System.out.println("Diary created successfully!");
        System.out.println("\n1. Unlock Diary");
        System.out.println("2. Lock Diary");
        System.out.println("3. Exit");

        System.out.print("Select an option: ");
        int choice = input.nextInt();


    }
}

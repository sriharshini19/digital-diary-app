import java.io.*;
import java.util.*;

public class DigitalDiary {

    static final String FILE_NAME = "diary.txt";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== DIGITAL DIARY APP =====");
            System.out.println("1. Add Diary Entry");
            System.out.println("2. View Diary Entries");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addEntry(sc);
                    break;

                case 2:
                    viewEntries();
                    break;

                case 3:
                    System.out.println("Exiting Digital Diary App...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 3);

        sc.close();
    }

    public static void addEntry(Scanner sc) {

        try {
            FileWriter fw = new FileWriter(FILE_NAME, true);
            BufferedWriter bw = new BufferedWriter(fw);

            System.out.print("Enter diary entry: ");
            String entry = sc.nextLine();

            bw.write(entry);
            bw.newLine();

            bw.close();

            System.out.println("Diary entry saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving diary entry.");
        }
    }

    public static void viewEntries() {

        try {
            File file = new File(FILE_NAME);

            if (!file.exists()) {
                System.out.println("No diary entries found.");
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));

            String line;

            System.out.println("\n===== DIARY ENTRIES =====");

            while ((line = br.readLine()) != null) {
                System.out.println("- " + line);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Error reading diary entries.");
        }
    }
}

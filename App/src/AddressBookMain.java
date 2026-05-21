import java.util.ArrayList;
import java.util.Scanner;

public class AddressBookMain {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<String> contacts = new ArrayList<>();

        contacts.add("John");
        contacts.add("David");

        System.out.println("Enter Name to Delete:");
        String name = scanner.nextLine();

        if (contacts.remove(name)) {
            System.out.println("Contact Deleted");
        } else {
            System.out.println("Contact Not Found");
        }

        System.out.println(contacts);
    }
}
import java.util.ArrayList;
import java.util.Scanner;

class Contact {

    String firstName;
    String lastName;

    public Contact(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public void display() {
        System.out.println(firstName + " " + lastName);
    }
}

public class AddressBookMain {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Contact> addressBook = new ArrayList<>();

        char choice;

        do {

            System.out.println("Enter First Name:");
            String firstName = scanner.nextLine();

            System.out.println("Enter Last Name:");
            String lastName = scanner.nextLine();

            Contact contact = new Contact(firstName, lastName);

            addressBook.add(contact);

            System.out.println("Add More Contacts? (y/n)");
            choice = scanner.next().charAt(0);
            scanner.nextLine();

        } while (choice == 'y');

        for (Contact contact : addressBook) {
            contact.display();
        }
    }
}
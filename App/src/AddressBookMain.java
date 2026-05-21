import java.util.ArrayList;
import java.util.Scanner;

class Contact {

    String firstName;
    String lastName;
    String address;
    String city;
    String state;
    String zip;
    String phoneNumber;
    String email;

    public Contact(String firstName, String lastName, String address,
                   String city, String state, String zip,
                   String phoneNumber, String email) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public void displayContact() {
        System.out.println(firstName + " " + lastName);
    }
}

public class AddressBookMain {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Contact> contacts = new ArrayList<>();

        contacts.add(new Contact("John", "Doe", "Street 1",
                "Chennai", "TN", "600001",
                "9876543210", "john@gmail.com"));

        System.out.println("Enter First Name to Edit:");
        String name = scanner.nextLine();

        for (Contact contact : contacts) {

            if (contact.firstName.equals(name)) {

                System.out.println("Enter New City:");
                contact.city = scanner.nextLine();

                System.out.println("Contact Updated");
                contact.displayContact();
            }
        }
    }
}
import java.util.ArrayList;
import java.util.HashMap;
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

class AddressBook {

    ArrayList<Contact> contacts = new ArrayList<>();

    public void addContact(Contact contact) {
        contacts.add(contact);
    }

    public void displayContacts() {

        for (Contact contact : contacts) {
            contact.display();
        }
    }
}

public class AddressBookMain {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        HashMap<String, AddressBook> addressBookMap = new HashMap<>();

        System.out.println("Enter Address Book Name:");
        String bookName = scanner.nextLine();

        AddressBook addressBook = new AddressBook();

        System.out.println("Enter First Name:");
        String firstName = scanner.nextLine();

        System.out.println("Enter Last Name:");
        String lastName = scanner.nextLine();

        Contact contact = new Contact(firstName, lastName);

        addressBook.addContact(contact);

        addressBookMap.put(bookName, addressBook);

        for (String name : addressBookMap.keySet()) {

            System.out.println("Address Book : " + name);

            addressBookMap.get(name).displayContacts();
        }
    }
}
import java.util.ArrayList;
import java.util.Scanner;   

class Contact {
    private String FirstName;
    private String LastName;
    private String PhoneNumber;
    private String Email;

    public Contact(String firstName, String lastName, String phoneNumber, String email) {
        this.FirstName = firstName;
        this.LastName = lastName;
        this.PhoneNumber = phoneNumber;
        this.Email = email;
    }
    public String getFirstName() {
        return FirstName;
    }
    public String getLastName() {
        return LastName;
    }

    public String getPhoneNumber() {
        return PhoneNumber;
    }

    public String getEmail() {
        return Email;
    }
    public void setEmail(String email) {
        Email = email;
    }
    public void setFirstName(String firstName) {
        FirstName = firstName;
    }
    public void setLastName(String lastName) {
        LastName = lastName;
    }
    public void setPhoneNumber(String phoneNumber) {
        PhoneNumber = phoneNumber;
    }

}

public class Task1 {
    public static void main(String[] args) {
        ArrayList<Contact> contacts = new ArrayList<>();
        System.out.println("MENU");
        System.out.println("1. Add Contact");
        System.out.println("2. Display Contacts");
        System.out.println("3. Search Contact ");
        System.out.println("4. Search and Delete Contact");
        System.out.println("5. Exit");

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your choice: ");
        int choice = scanner.nextInt();
        while (choice != 5) {
            switch (choice) {
                case 1:
                    System.out.println("Enter First Name: ");
                    String firstName = scanner.next();
                    System.out.println("Enter Last Name: ");
                    String lastName = scanner.next();
                    System.out.println("Enter Phone Number: ");
                    String phoneNumber = scanner.next();
                    System.out.println("Enter Email: ");
                    String email = scanner.next();
                    contacts.add(new Contact(firstName, lastName, phoneNumber, email));
                    break;
                case 2:
                    for (Contact contact : contacts) {
                        System.out.println("Name: " + contact.getFirstName() + " " + contact.getLastName() +
                                ", Phone: " + contact.getPhoneNumber() + ", Email: " + contact.getEmail());
                    }
                    break;
                case 3:
                    System.out.println("Enter First Name to search: ");
                    String searchName = scanner.next();
                    for (Contact contact : contacts) {
                        if (contact.getFirstName().equalsIgnoreCase(searchName)2) {
                            System.out.println("Found: " + contact.getFirstName() + " " + contact.getLastName() +
                                    ", Phone: " + contact.getPhoneNumber() + ", Email: " + contact.getEmail());
                        }
                    }
                    break;
                case 4:
                    System.out.println("Enter First Name to delete: ");
                    String deleteName = scanner.next();
                    for (Contact contact : contacts) {
                        if (contact.getFirstName().equalsIgnoreCase(deleteName)) {
                            contacts.remove(contact);
                            break;
                        }
                    }
                    System.out.println("Contact deleted if it existed.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            System.out.println("Enter your choice: ");
            choice = scanner.nextInt();
        }
        
    }

}
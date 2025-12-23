package com.addressbook;

import java.util.ArrayList;
import java.util.Scanner;

public class AddressBook {

    private ArrayList<Person> contacts = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    // Add Contact
    public void addContact() {

        System.out.println("Enter First Name:");
        String firstName = sc.nextLine();

        System.out.println("Enter Last Name:");
        String lastName = sc.nextLine();

        System.out.println("Enter Address:");
        String address = sc.nextLine();

        System.out.println("Enter City:");
        String city = sc.nextLine();

        System.out.println("Enter State:");
        String state = sc.nextLine();

        System.out.println("Enter Zip:");
        int zip = sc.nextInt();
        sc.nextLine(); // clear buffer

        System.out.println("Enter Phone Number:");
        long phone = sc.nextLong();
        sc.nextLine(); // clear buffer

        System.out.println("Enter Email:");
        String email = sc.nextLine();

        Person person = new Person(firstName, lastName, address,
                city, state, zip, phone, email);

        contacts.add(person);
        System.out.println("✅ Contact Added Successfully");
    }

    // Edit Contact
    public void editContact() {

        System.out.println("Enter First Name to Edit:");
        String name = sc.nextLine();

        for (Person p : contacts) {
            if (p.getFirstName().equalsIgnoreCase(name)) {

                System.out.println("Enter New Address:");
                p.setAddress(sc.nextLine());

                System.out.println("Enter New City:");
                p.setCity(sc.nextLine());

                System.out.println("Enter New State:");
                p.setState(sc.nextLine());

                System.out.println("Enter New Zip:");
                p.setZip(sc.nextInt());
                sc.nextLine();

                System.out.println("Enter New Phone:");
                p.setPhoneNumber(sc.nextLong());
                sc.nextLine();

                System.out.println("Enter New Email:");
                p.setEmail(sc.nextLine());

                System.out.println("✅ Contact Updated");
                return;
            }
        }
        System.out.println("❌ Contact Not Found");
    }

    // Delete Contact
    public void deleteContact() {

        System.out.println("Enter First Name to Delete:");
        String name = sc.nextLine();

        for (Person p : contacts) {
            if (p.getFirstName().equalsIgnoreCase(name)) {
                contacts.remove(p);
                System.out.println("✅ Contact Deleted");
                return;
            }
        }
        System.out.println("❌ Contact Not Found");
    }

    // Display Contacts
    public void displayContacts() {

        if (contacts.isEmpty()) {
            System.out.println("No Contacts Available");
            return;
        }

        for (Person p : contacts) {
            System.out.println(p);
        }
    }
}

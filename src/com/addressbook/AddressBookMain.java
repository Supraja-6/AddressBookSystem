package com.addressbook;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class AddressBookMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Map<String, AddressBook> addressBookMap = new HashMap<>();

        while (true) {

            System.out.println("\n--- ADDRESS BOOK SYSTEM ---");
            System.out.println("1. Add Address Book");
            System.out.println("2. Select Address Book");
            System.out.println("3. Exit");
            System.out.println("Enter choice:");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                case 1:
                    System.out.println("Enter Address Book Name:");
                    String name = sc.nextLine().toLowerCase().trim();
                    addressBookMap.put(name, new AddressBook());
                    System.out.println("✅ Address Book Created");
                    break;

                case 2:
                    System.out.println("Enter Address Book Name:");
                    String bookName = sc.nextLine().toLowerCase().trim();

                    AddressBook book = addressBookMap.get(bookName);
                    if (book == null) {
                        System.out.println("❌ Address Book Not Found");
                        break;
                    }

                    boolean flag = true;
                    while (flag) {

                        System.out.println("\n1. Add Contact");
                        System.out.println("2. Edit Contact");
                        System.out.println("3. Delete Contact");
                        System.out.println("4. Display Contacts");
                        System.out.println("5. Back");

                        int option = sc.nextInt();
                        sc.nextLine(); // clear buffer

                        switch (option) {
                            case 1:
                                book.addContact();
                                break;
                            case 2:
                                book.editContact();
                                break;
                            case 3:
                                book.deleteContact();
                                break;
                            case 4:
                                book.displayContacts();
                                break;
                            case 5:
                                flag = false;
                                break;
                            default:
                                System.out.println("Invalid Option");
                        }
                    }
                    break;

                case 3:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}

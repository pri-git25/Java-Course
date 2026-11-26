package Week11;

import java.util.ArrayList; // Import ArrayList for storing books
import java.util.Scanner;   // Import Scanner for user input

public class LibraryBookManagement {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Store book titles in a dynamic list
        ArrayList<String> books = new ArrayList<>();

        // Store the availability status of each book
        // true means available; false means borrowed
        ArrayList<Boolean> availability = new ArrayList<>();

        int choice; // Stores the user's menu choice

        // Display the menu at least once and repeat until Exit is chosen
        do {
            System.out.println("\n==================================");
            System.out.println("     COMMUNITY LIBRARY SYSTEM");
            System.out.println("==================================");
            System.out.println("1. Add a book");
            System.out.println("2. Borrow a book");
            System.out.println("3. Return a book");
            System.out.println("4. Display all books");
            System.out.println("5. Search for a book");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            // Validate that the menu choice is an integer
            while (!input.hasNextInt()) {
                System.out.println(
                    "Invalid choice. Enter a number from 1 to 6."
                );
                input.next(); // Discard invalid input
                System.out.print("Enter your choice: ");
            }

            // Read the menu choice
            choice = input.nextInt();

            // Consume the newline left by nextInt()
            input.nextLine();

            // Select the operation based on the user's choice
            switch (choice) {

                case 1:
                    // Add a new book to the collection
                    System.out.print("Enter book title: ");
                    String newBook = input.nextLine().trim();

                    // Ensure that the title is not empty
                    if (newBook.isEmpty()) {
                        System.out.println("Book title cannot be empty.");
                    } else {
                        // Add the title and mark the book as available
                        books.add(newBook);
                        availability.add(true);
                        System.out.println("Book added successfully.");
                    }
                    break;

                case 2:
                    // Borrow a book using its title
                    System.out.print("Enter title of the book to borrow: ");
                    String borrowTitle = input.nextLine().trim();

                    int borrowIndex = -1; // -1 means no suitable book found

                    // Search for a matching book that is available
                    for (int i = 0; i < books.size(); i++) {
                        if (books.get(i).equalsIgnoreCase(borrowTitle)
                                && availability.get(i)) {
                            borrowIndex = i;
                            break; // Stop searching when a match is found
                        }
                    }

                    // Check whether an available copy was found
                    if (borrowIndex == -1) {
                        boolean found = false;

                        // Check whether the title exists but is borrowed
                        for (String book : books) {
                            if (book.equalsIgnoreCase(borrowTitle)) {
                                found = true;
                                break;
                            }
                        }

                        if (found) {
                            System.out.println(
                                "This book is already borrowed."
                            );
                        } else {
                            System.out.println("Book not found.");
                        }
                    } else {
                        // Mark the selected book as borrowed
                        availability.set(borrowIndex, false);
                        System.out.println("Book borrowed successfully.");
                    }
                    break;

                case 3:
                    // Return a book that is currently borrowed
                    System.out.print("Enter title of the book to return: ");
                    String returnTitle = input.nextLine().trim();

                    int returnIndex = -1; // Stores the matching book index

                    // Search for the specified borrowed book
                    for (int i = 0; i < books.size(); i++) {
                        if (books.get(i).equalsIgnoreCase(returnTitle)
                                && !availability.get(i)) {
                            returnIndex = i;
                            break; // Stop when a borrowed match is found
                        }
                    }

                    // Check whether a borrowed copy was found
                    if (returnIndex == -1) {
                        boolean found = false;

                        // Check whether the title exists in the collection
                        for (String book : books) {
                            if (book.equalsIgnoreCase(returnTitle)) {
                                found = true;
                                break;
                            }
                        }

                        if (found) {
                            System.out.println(
                                "This book is not currently borrowed."
                            );
                        } else {
                            System.out.println("Book not found.");
                        }
                    } else {
                        // Mark the returned book as available
                        availability.set(returnIndex, true);
                        System.out.println("Book returned successfully.");
                    }
                    break;

                case 4:
                    // Display all books and their current status
                    System.out.println("\n--- LIBRARY BOOK LIST ---");

                    // Check whether the collection is empty
                    if (books.isEmpty()) {
                        System.out.println("No books in the library.");
                    } else {
                        // Display each book with its availability status
                        for (int i = 0; i < books.size(); i++) {
                            String status;

                            if (availability.get(i)) {
                                status = "Available";
                            } else {
                                status = "Borrowed";
                            }

                            System.out.println((i + 1) + ". "
                                    + books.get(i) + " - " + status);
                        }
                    }

                    // Count available and borrowed books
                    int availableCount = 0;
                    int borrowedCount = 0;

                    for (Boolean available : availability) {
                        if (available) {
                            availableCount++;
                        } else {
                            borrowedCount++;
                        }
                    }

                    // Display the collection statistics
                    System.out.println("----------------------------------");
                    System.out.println("Total books: " + books.size());
                    System.out.println("Available books: " + availableCount);
                    System.out.println("Borrowed books: " + borrowedCount);
                    break;

                case 5:
                    // Search for a book using its title or part of its title
                    System.out.print("Enter title to search: ");
                    String searchTitle = input.nextLine().trim();

                    boolean foundBook = false; // Tracks search results

                    // Compare the search text with each book title
                    for (int i = 0; i < books.size(); i++) {
                        if (books.get(i).toLowerCase()
                                .contains(searchTitle.toLowerCase())) {

                            // Determine the current availability status
                            String status = availability.get(i)
                                    ? "Available" : "Borrowed";

                            System.out.println("Title: " + books.get(i));
                            System.out.println("Status: " + status);

                            foundBook = true;
                        }
                    }

                    // Inform the user if there were no matches
                    if (!foundBook) {
                        System.out.println("No matching book found.");
                    }
                    break;

                case 6:
                    // Exit the library management system
                    System.out.println(
                        "Thank you for using the library system."
                    );
                    break;

                default:
                    // Handle menu choices outside the range 1 to 6
                    System.out.println(
                        "Invalid choice. Select 1 to 6."
                    );
            }

        } while (choice != 6); // Repeat until the user selects Exit

        // Close the Scanner
        input.close();
    }
}

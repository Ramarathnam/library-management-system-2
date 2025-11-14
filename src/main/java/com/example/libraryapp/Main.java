package com.example.libraryapp;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BookDAO dao = new BookDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== 📚 Library Menu ===");
            System.out.println("1. Add Book");
            System.out.println("2. Show All Books");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input! Try again.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter book title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter author: ");
                    String author = sc.nextLine();

                    dao.addBook(title, author);
                    break;

                case 2:
                    System.out.println("\nBooks in Library:");
                    dao.getAllBooks().forEach(System.out::println);
                    break;

                case 3:
                    System.out.println("Goodbye");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice! Please select 1–3.");
            }
        }
    }
}

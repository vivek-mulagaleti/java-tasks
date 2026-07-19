package library.service;

import library.model.Book;
import library.model.Ebook;
import library.model.PrintedBook;
import java.util.Scanner;

public class Library {
    private Book arr[] = new Book[10];
    Scanner sc = new Scanner(System.in);
    private int count = 0;

    public void addBook() {
        System.out.println("Enter Book ID:");
        int id = Integer.parseInt(sc.nextLine());
        System.out.println("Enter Book Name:");
        String BookName = sc.nextLine();
        System.out.println("Book Price:");
        float BookPrice = Float.parseFloat(sc.nextLine());
        System.out.println("Book Author:");
        String Author = sc.nextLine();
        System.out.print("Which type of Book:");
        System.out.println("1:Ebook\n2:Printed book");
        int choice = Integer.parseInt(sc.nextLine());
        if (choice == 1) {
            System.err.println("Enter The Book Link:");
            String Link = sc.nextLine();
            System.out.println("Number Of Copies:");
            int Copies = Integer.parseInt(sc.nextLine());
            Ebook ebook = new Ebook();
            ebook.setData(id, BookName, BookPrice, Author, Link, Copies);
            arr[count] = ebook;
            count++;
        } else if (choice == 2) {
            System.out.println("Enter The Book Self:");
            int SelfNumber = Integer.parseInt(sc.nextLine());
            System.out.println("Number Of Copies:");
            int Copies = Integer.parseInt(sc.nextLine());
            PrintedBook pbook = new PrintedBook();
            
            pbook.setData(id, BookName, BookPrice, Author, Copies, SelfNumber);

            arr[count]=pbook;
            count++;
        }
        System.out.println("Book added");

    }

    public void displayBooks() {
        for (int i = 0; i < count; i++) {
            System.out.println("===========================");
            arr[i].displayDetails();
            System.out.println("===========================");
        }
    }

    public void searchBook() {
        String Book;
        System.out.println("Enter the book Name:");
        Book = sc.nextLine();
        int found=0;
        for (int i = 0; i < count; i++) {
            String PresentBook = arr[i].getBookName();
            if (PresentBook.equalsIgnoreCase(Book)) {
                arr[i].displayDetails();
                found=1;
                break;
            }
        }
        if(found==0){
            System.out.println("Book not found");
        }
        
    }

    public void borrowBook() {
        String Book;
        System.out.println("Enter the Book Name:");
        Book = sc.nextLine();
        for (int i = 0; i < count; i++) {
            String PresentBook = arr[i].getBookName();
            if (PresentBook.equalsIgnoreCase(Book)) {
                if (arr[i].getCopies() != 0) {
                    arr[i].displayDetails();
                    arr[i].updateAvalibleCopies();
                    System.out.println("book borrowed");
                    break;
                } else {
                    System.out.println("No copies avalible");
                }
            }
        }
    }

    public void returnBook() {
        String Book;
        System.out.println("Enter the Book Name:");
        Book = sc.nextLine();
        for (int i = 0; i < count; i++) {
            String PresentBook = arr[i].getBookName();
            if (PresentBook.equalsIgnoreCase(Book)) {
                System.out.println("Book returned");
                arr[i].updateAvalibleCopies();
                break;
            }
        }
    }
    sc.close();
}

package library.app;
import java.util.Scanner;

import library.service.*;
public class Main {
    public static void main(String[] args) {
        int choice;
        Scanner sc=new Scanner(System.in);
        Library lib=new Library();
        do{
            System.out.println("========Library Management System=======");
            System.out.println("1:Add Book\n2:Display Books\n3:Search\n4:Borrow\n5:Return Book\n6:Exit");
            System.out.println("Enter Your Choice:");
            choice=Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    lib.addBook();
                    break;
                case 2:
                    lib.displayBooks();
                    break;
                case 3:
                    lib.searchBook();
                    break;
                case 4:
                    lib.borrowBook();
                    break;
                case 5:
                    lib.returnBook();
                    break;
                case 6:
                    System.out.println("exiting....");
                    break;
                default:
                    System.out.println("Choose The Number From List Only");
                    break;
            }
        }while(choice!=6);
        sc.close();
    }
}

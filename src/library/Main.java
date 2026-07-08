package library;

import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        Library lib=new Library();
        Student stu=new Student("Gaurav");
        Librarian admin=new Librarian("Admin");

        int choice;

        do{
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");
            choice=sc.nextInt();

            switch(choice){
                case 1:
                    System.out.print("Book ID: ");
                    int id=sc.nextInt();
                    sc.nextLine();
                    System.out.print("Book Title: ");
                    String title=sc.nextLine();
                    Book b=new Book(id,title);
                    admin.addBook(b);
                    lib.addBook(b);
                    break;

                case 2:
                    lib.displayBooks();
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    Book s=lib.searchBook(sc.nextInt());
                    if(s!=null) s.display();
                    else System.out.println("Book not found.");
                    break;

                case 4:
                    System.out.print("Enter Book ID: ");
                    Book i=lib.searchBook(sc.nextInt());
                    if(i!=null) stu.borrowBook(i);
                    else System.out.println("Book not found.");
                    break;

                case 5:
                    System.out.print("Enter Book ID: ");
                    Book r=lib.searchBook(sc.nextInt());
                    if(r!=null) stu.returnBook(r);
                    else System.out.println("Book not found.");
                    break;

                case 6:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        }while(choice!=6);

        sc.close();
    }
}

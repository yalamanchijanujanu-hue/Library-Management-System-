import java.util.Scanner;

class Book {
    int id;
    String title;
    boolean issued;

    Book(int id, String title) {
        this.id = id;
        this.title = title;
        this.issued = false;
    }
}

public class LibraryManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Book[] books = new Book[10];
        int count = 0;
        int choice;

        do {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1.Add Book");
            System.out.println("2.View Books");
            System.out.println("3.Issue Book");
            System.out.println("4.Return Book");
            System.out.println("5.Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    System.out.print("Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Book Title: ");
                    String title = sc.nextLine();

                    books[count++] = new Book(id,title);

                    System.out.println("Book Added.");
                    break;

                case 2:
                    for(int i=0;i<count;i++) {
                        System.out.println("ID : "+books[i].id);
                        System.out.println("Title : "+books[i].title);
                        System.out.println("Status : "+(books[i].issued?"Issued":"Available"));
                        System.out.println("----------------");
                    }
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    int issue=sc.nextInt();

                    for(int i=0;i<count;i++) {
                        if(books[i].id==issue) {
                            books[i].issued=true;
                            System.out.println("Book Issued.");
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter Book ID: ");
                    int ret=sc.nextInt();

                    for(int i=0;i<count;i++) {
                        if(books[i].id==ret) {
                            books[i].issued=false;
                            System.out.println("Book Returned.");
                        }
                    }
                    break;

                case 5:
                    System.out.println("Thank You");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while(choice!=5);

        sc.close();
    }
}

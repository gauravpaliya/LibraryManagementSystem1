package library;

public class Librarian extends User{

    public Librarian(String n){
        super(n);
    }

    @Override
    public void showRole(){
        System.out.println("Librarian : "+name);
    }

    public void addBook(Book book){
        System.out.println("Book added : "+book.getTitle());
    }
}

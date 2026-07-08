package library;

public class Book {
    private int id;
    private String title;
    private boolean issued;

    public Book(int bookId,String bookTitle){
        id=bookId;
        title=bookTitle;
        issued=false;
    }

    public int getId(){ return id; }
    public String getTitle(){ return title; }
    public boolean isIssued(){ return issued; }

    public void issueBook(){ issued=true; }
    public void returnBook(){ issued=false; }

    public void display(){
        System.out.println(id+" - "+title+" - "+(issued?"Issued":"Available"));
    }
}

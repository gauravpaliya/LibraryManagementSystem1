package library;

public class Student extends User implements Borrowable{

    public Student(String n){
        super(n);
    }

    @Override
    public void showRole(){
        System.out.println("Student : "+name);
    }

    @Override
    public void borrowBook(Book book){
        if(!book.isIssued()){
            book.issueBook();
            System.out.println(name+" borrowed "+book.getTitle());
        }else{
            System.out.println("Book already issued.");
        }
    }

    @Override
    public void returnBook(Book book){
        if(book.isIssued()){
            book.returnBook();
            System.out.println(name+" returned "+book.getTitle());
        }else{
            System.out.println("Book is already available.");
        }
    }
}

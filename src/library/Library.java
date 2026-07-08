package library;

public class Library {
    Book[] books=new Book[5];
    int count=0;

    public void addBook(Book book){
        if(count<books.length){
            books[count]=book;
            count++;
        }else{
            System.out.println("Library Full");
        }
    }

    public void displayBooks(){
        for(int i=0;i<count;i++){
            books[i].display();
        }
    }

    public Book searchBook(int id){
        for(int i=0;i<count;i++){
            if(books[i].getId()==id){
                return books[i];
            }
        }
        return null;
    }
}

package PiyushSirClass;

class Book{
    String title;
    String author;
    Book(String title,String author){
        this.title=title;
        this.author=author;
    }
    void displayinfo(){
        System.out.println("tittle" + title+"author"+author);
    }
}
public class class1{
    public static void main(String[] args) {
        Book book=new Book("234","varunchuab");
        book.displayinfo();

    }
}

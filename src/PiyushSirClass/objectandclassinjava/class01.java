package PiyushSirClass.objectandclassinjava;

class Book{
    //link -----https://piyushkhandelwal993.github.io/13.Objects&Classes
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
public class class01{
    public static void main(String[] args) {
        Book book=new Book("234","varunchuab");
        book.displayinfo();

    }
}


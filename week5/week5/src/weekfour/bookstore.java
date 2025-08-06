package weekfour;

public class bookstore {
    //task 2
    static int totalnumbooksold = 400;
    String bookname;
    String author;
    double price;
    public bookstore() {   //ctor yazdim task 3 btw
        System.out.println("I'm inside the constructor 1 method");
    
    }
    public bookstore(String bookname, String author, double price) { //task4
        this.bookname = bookname;
        this.author = author;
        this.price = price;
        System.out.println("I'm inside the constructor 2 method");
    
    } //task5
    public void setbookname(String bookname){
        this.bookname = bookname;
    }   
    public void setAuthor(String author) {
        this.author = author;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    
    public String getAuthor() {
        return author;
    }

    public String getBookname() {
        return bookname;
    }
    public double getPrice() {
        return price;
    }
}

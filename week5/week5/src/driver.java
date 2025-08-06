import weekfive.market;
import weekfour.bookstore;


public class driver {
    public static void main(String[] args) {
        bookstore bookshop1 = new bookstore();
        bookstore bookshop2 = new bookstore("aaa", "ben", 15);
        System.out.println("ismi: "+bookshop2.getBookname());
        System.out.println("yazari: "+bookshop2.getAuthor());
        System.out.println("fiyati: "+bookshop2.getPrice());
        
        market cookieshop = new market();
        cookieshop.greeting("lady");
    
        market fruit1 = new market("appel", 3);
        fruit1.sellproduct();
        market fruit2 = new market("bananana", 4);
        fruit2.sellproduct();
        System.out.println("num of produt"+ market.getNumstock());
        System.out.println("num of sold"+ market.getTotalproductsold());
        fruit1.increase(0.30);
        fruit2.increase(0.25);
    }
}

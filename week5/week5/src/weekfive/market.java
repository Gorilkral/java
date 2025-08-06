package weekfive;



public class market {
    static int totalproductsold = 200;
    String productname;
    double price;
    static int numstock = 500;

    public market() {}
    public market(String productname, double price) {
        this.productname = productname;
        this.price = price;
       
    }

    public static void setNumstock(int numstock) {
        market.numstock = numstock;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setProductname(String productname) {
        this.productname = productname;
    }

    public static void setTotalproductsold(int totalproductsold) {
        market.totalproductsold = totalproductsold;
    }

    public static int getNumstock() {
        return numstock;
    }

    public double getPrice() {
        return price;
    }

    public String getProductname() {
        return productname;
    }

    public static int getTotalproductsold() {
        return totalproductsold;
    }
    
    
    public void sellproduct(){
        System.out.println("selling" + productname);
        numstock--;
        totalproductsold++;


    }
    public void greeting(String prmcustomer){
        System.out.println("heelo la" + prmcustomer);
    }
    public void increase(double percent){
        this.price = price+price*percent;
        System.out.println("the price increased by"+percent);
    }
}
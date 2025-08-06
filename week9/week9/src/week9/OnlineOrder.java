package week9;

public class OnlineOrder {
    static boolean isFilled = false;
    static boolean isConfirmed = false;
    static double itemCost = 30.99;
    String shipping = "Regular";
    String couponCode;

    public static void main(String[] args) {

        if (itemCost > 24.00){
            System.out.println("High value item!");
        }
        if (isFilled) {
            System.out.println("Shipping");
        }
        else {
            System.out.println("order not ready");
        }
        OnlineOrder conditionObj = new OnlineOrder();
        System.out.println(conditionObj.calculateShipping());
        System.out.println(conditionObj.calculateShippingSwitch());
        conditionObj.confirmShopping(25.50);
        conditionObj.informCustomer();
        System.out.println(conditionObj.issueCoupon(4));
    }
    public double calculateShipping(){
        if (shipping.equals("Regular")){
            return 0;
        }
        else if (shipping.equals("Express")){
            if (couponCode.equals("ship50")){
                return 0.85;
            }
            else{
                return 1.75;
            }
        }
        else {
            return 0.50;
        }
    }
    public double calculateShippingSwitch(){
        double shippingCost = switch (shipping) {
            case "Regular" : yield 0;
            case "Express" : yield 1.75;
            default : yield 0.50;
        };
        return shippingCost;
    }
    static void confirmShopping(double prmPayment){
        if (isFilled && prmPayment>=itemCost) {
            System.out.println("shipping confirmed");
            isConfirmed = true;
        }
        else {
            System.out.println("order in the process");
            isConfirmed = false;
        }
    }
    public String issueCoupon(int prmNumProduct) {
        String coupon = switch (prmNumProduct) {
            case 2 : yield "you get %25";
            case 4 : yield "you get %35";
            case 5 : yield "you get %50";
            default : yield "you get %5";
        };
        return coupon;
    }
    public void informCustomer(){
        if (isConfirmed) {
            System.out.println("your order is confirmed");
        }
        else {
            System.out.println("unable to confirm your order");
        }
    }

}

public class App {

    static int hesap(int x, int y){
        return x + y;
    }
    static double hesap(double a, double b){
        return a + b;
    }
    public static void main(String[] args) {
        System.out.println(hesap(1, 2));
        System.out.println(hesap(2.7, 3.9));
    }

}

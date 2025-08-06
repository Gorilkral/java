package week7;

public class Week7 {
    public static void main(String[] args) {

    int zebrasInZoo = 10;
    int giraffesInZoo = 8;
    int totalAnimalInZoo = zebrasInZoo + giraffesInZoo;
    System.out.println("total animals in zoo is: " + totalAnimalInZoo);

    double subtotal = 40;
    double tax = 0.080;
    double total = subtotal + subtotal * tax;
    System.out.println("total price is; " + total);
    double perPerson = total / 4;
    System.out.println("bill divided by 4 people is: " + perPerson);

    int numStudents = 44;
    int leftOut = numStudents % 3;
    System.out.println("num of students that left out is: " + leftOut);

    int expression1 = 5 % 2 - (4 * 2 - 1);
    System.out.println(expression1);

    int avr = (10 + 20 + 45) / 3;
    System.out.println("average of these 3 nums is: " + avr);

    int a = 4, b = 2;
    boolean ex1 = !(a == 8 && (b>= a || a != a));
    System.out.println(ex1);
    boolean ex2 = a == b || !(b>3);
    System.out.println(ex2);
    boolean ex3 = !(b <= a && b != a + b);
    System.out.println(ex3);

    int x = 10;
    int y = 25;
    int z = 5;
    int max1 = x > y ? x : y;
    max1 = max1 > z ? max1 : z;
    System.out.println(max1);

    int max2 = (x > y) ? (x > z ? x : z) : (y > z ? y : z);
    System.out.println(max2);
    
    int max = x > y ? x : y > z? y: z > x ? z : x;
    System.out.println(max);
    }
}

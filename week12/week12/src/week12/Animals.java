package week12;

public class Animals {
    protected String name;
    protected int speed;
    public Animals(String name, int speed){
        this.name = name;
        this.speed = speed;
    }
    protected void run(){
        System.out.println("A " + this.name + " can run " + this.speed + " km/h");
    }
    protected final void singSongs(){
        System.out.println("animals can't sing songs");
    }
    public static void main(String[] args) {
        Animals tigerObj = new Tiger("Tiger", 50);
        Animals catObj = new cat("Cat", 48);
        Animals deerObj = new Deer("Deer", 90, 2);
        Animals dogObj = new Dog("Dog", 30);
        tigerObj.run();
        catObj.run();
        deerObj.run();
        dogObj.run();

    }
}



package week12;

public class Deer extends Animals{
    protected int numOfHorn;
    public Deer(String name, int speed, int numOfHorn) {
        super(name, speed);
        this.numOfHorn = numOfHorn;
    }
    @Override
    protected void run(){
        System.out.println("A " + this.name + " can run " + this.speed + " km/h");
        System.out.println("herbivore");
    }
}

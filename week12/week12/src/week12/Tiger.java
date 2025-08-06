package week12;

public class Tiger extends Animals{
    public Tiger(String name, int speed) {
        super(name, speed);
    }
    @Override
    protected void run(){
        System.out.println("A " + this.name + " can run " + this.speed + " km/h");
        System.out.println("carnivore");
    }
}

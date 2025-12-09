package Day02;

public class Truck extends Car{
    private int loadweight;

    public Truck(String name, int fuel, int speed, int year) {
        super(name, fuel, speed, year);
        this.loadweight = 0;
    }


    public void load(int load){
        loadweight = loadweight + load;
        System.out.println("현재 적재량:" + load);
    }
}

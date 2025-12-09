package Day04;

public class Coffee {
    String name;
    Integer price;

    public Coffee(String name, Integer price) {
        this.name = name;
        this.price = price;
    }


    public String getName() {
        return name;
    }

    public Integer getPrice() {
        return price;
    }

    void getInfo(){
        System.out.println("커피 이름:" + this.name + "가격" + this.price);
    }
}

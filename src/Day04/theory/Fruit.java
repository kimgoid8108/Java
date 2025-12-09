package Day04.theory;

public class Fruit {
    private String name;
    private Integer sugar;


    public Fruit(String name, Integer sugar) {
        this.name = name;
        this.sugar = sugar;
    }

    public Fruit() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getSugar() {
        return sugar;
    }

    public void setSugar(Integer sugar) {
        this.sugar = sugar;
    }

    void getInfo(){
        System.out.println(this.name);
        System.out.println(this.sugar);
    }
}

package Day04.theory;

public class ToyBox {
    private String name;
    private String brand;
    private Integer age;


    public ToyBox(String name, String brand, Integer age) {
        this.name = name;
        this.brand = brand;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    void getInfo(){
        System.out.println(this.name);
        System.out.println(this.brand);
        System.out.println(this.age);
    }
}

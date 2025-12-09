package Day03.supermarket;

abstract class Fruit {
    String name;
    int sugar;
    String color;

    public Fruit(String name, int sugar, String color) {
        this.name = name;
        this.sugar = sugar;
        this.color = color;
    }

    abstract void getInfo();
}

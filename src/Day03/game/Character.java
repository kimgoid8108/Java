package Day03.game;

abstract class Character {
    private Integer hp;
    private Integer mp;
    abstract void attack();
    abstract void special_attack();
}

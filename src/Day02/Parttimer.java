package Day02;

public class Parttimer {
    private String name;
    private int age;
    private int wage;
    private Schedule schedule;

    public Parttimer(String name, int age, int wage ) {
        this.name = name;
        this.age = age;
        this.wage = wage > 10030 ? wage : 10030;
        this.schedule = new Schedule("금", 10, 14);
    }

    void introduce() {
        System.out.println("이름:" + name);
        System.out.println("나이:" + age);
        System.out.println("시급:" + wage);
        this.schedule.timetable();
    }


    void ChangeWage(int a) {
        if(this.wage > 10320) {
            System.out.println("아니 최저시급보다 덜 주면 어떻게 해요.....");
        } else {
            this.wage = a;
            System.out.println("현재 시급:" + a);
        }
    }
}

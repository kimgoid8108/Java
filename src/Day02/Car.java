package Day02;



// Truck 클래스 [name, fuel, speed, isEngineOn, loadWeight] + engine() + + acc() + stop() + load()[현재 몇 kg]
public class Car {
    private String name;
    private int fuel;
    private int speed;
    private int year;
    private boolean isEngineOn;

    public Car(String name, int fuel, int speed, int year) {
        this.name = name;
        this.fuel = fuel;
        this.speed = speed;
        this.year = year;
        this.isEngineOn = false;
    }

    void engine() {
        this.isEngineOn = !this.isEngineOn;
        String status = this.isEngineOn ? "시동 켜짐" : "시동 꺼짐";
        System.out.println(status);
    }
    // accelerate 함수: 엔진이 켜져있으면 -> {출발!, 스피드 10 오름, 연료는 -1}, 안 켜져있으면 -> 시동을 먼저 켜주세요!
    // break 함수: 스피드를 0으로 만들기
    void accelerate(){
        if(!this.isEngineOn) {
            System.out.println("시동을 먼저 켜주세요!!");
            return;
        }
        System.out.println("출발!");
        this.speed = speed + 10;
        this.fuel = fuel - 1;
        System.out.println("현재 속도:" + this.speed);
        System.out.println("남은 연료:" + this.fuel);
        }




        void status() {
        System.out.println("차 이름:" +this.name);
            System.out.println("연료:" +this.fuel);
            System.out.println("속도:" +this.speed);
            System.out.println("차 연식:" +this.year);
            System.out.println("차 엔진상태:" +(this.isEngineOn ? "엔진 켜짐" : " 엔진 꺼짐"));
        }

    void brake() {
        this.speed = 0;
        System.out.println("브레이크! 속도 0이 되었습니다.");
    }



}















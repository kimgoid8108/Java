    // 속성[변수] + 함수
    // 접근 제어자: Private - protected - default - public
    // private: 나만 가능
    // protected: 부모 안에서만 가능
    // default + public: 어디에서든지 가능


public class studnet {

    String name;
    int age;


    public studnet(String name,int age) {
        this.name = name;
        this.age = age;
    }

    void studying(){
        System.out.println("공부중 빠샤");
    }

}

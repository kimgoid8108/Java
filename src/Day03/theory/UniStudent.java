package Day03.theory;

public class UniStudent extends Student {
    private Laptop laptop;
    private Major major;


    public UniStudent(String name, Integer age, String gender, Laptop laptop, Major major) {
        super(name, age, gender);
        this.laptop = laptop;
        this.major = major;
    }

    void parttime(){
        System.out.println("파트타임 알바합니다!");
    }
}

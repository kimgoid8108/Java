package Day04.theory;


import java.util.ArrayList;

public class Example03 {
    public static void main(String[] args) {
       IStudent is = stlist -> {
           int sum = 0;
           for(int i=0;i<stlist.size();i++){
               sum = sum + stlist.get(i).getAge();
           }
           return (double) (sum/stlist.size());
       };
       ArrayList<Student> list = new ArrayList<>();
       list.add(new Student("여진아", 20));
        list.add(new Student("영철이", 20));
        list.add(new Student("영선이", 20));
        list.add(new Student("율이", 20));
        list.add(new Student("정우", 20));

        System.out.println(is.avg(list));
    }
}

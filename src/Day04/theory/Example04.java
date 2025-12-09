package Day04.theory;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;

public class Example04 {
    public static void main(String[] args) {
        Function<String, String> hello = (x)  -> x + " 하이 ";
        System.out.println(hello.apply("영철"));

        Consumer<String> print = s -> System.out.println(s);
        print.accept("hello");

        // BiConsumer
        // A반 학생 리스트, B반 학생 리스트
        // 전체 평균 나이를 콘솔로 찍어주는 함수

        BiConsumer<List<Student>, List<Student>> avg = (aClass, bClass) -> {
            int totalAge = aClass.size() +  bClass.size();
            int sum = 0;

            for (Student s : aClass) sum += s.getAge();
            for (Student s : bClass) sum += s.getAge();



            double avgAge = (double) sum / totalAge;
            System.out.println("A반 B반 전체 나이 평균: " + avgAge);

    };
        List<Student> A = new ArrayList<>();
        A.add(new Student("영철", 26));
        A.add(new Student("명철", 25));
        A.add(new Student("양철", 30));


        List<Student> B = new ArrayList<>();
        B.add(new Student("용철", 20));
        B.add(new Student("망철", 23));
        B.add(new Student("얼철", 25));


        avg.accept(A,B);
    }
}

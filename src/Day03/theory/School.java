package Day03.theory;

// 컬렉션 프레임워크 [도구 모음]
// ArrayList[동적 리스트] vs 변수명[정적 리스트]
// Set
// Map
// ...


import java.util.ArrayList;

public class School {

    public static void main(String[] args) {

        ArrayList<Student> studentlist = new ArrayList<>();
        studentlist.add(new Student("이영철", 25, "남자"));
        studentlist.add(new Student("손정우", 25, "남자"));

        for(int i = 0; i<studentlist.toArray().length; i++){
            studentlist.get(i).introduce();
        }

    }
}

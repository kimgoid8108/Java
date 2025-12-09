package Day02;

import java.util.Scanner;

// 학생 프로그램
// 이름, 나이, 수강료
// 1. 학생 등록 [10명까지 가능]
// 2. 학생 삭제
// 3. 학생 전체 조회
// 4. 프로그램 종료
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Students Students[]  = new Students[10];
        int count = 0;

        while (true) {
            System.out.println("====================");
            System.out.println("1. 학생 등록");
            System.out.println("2. 학생 삭제");
            System.out.println("3. 학생 전체 조회");
            System.out.println("4. 프로그램 종료");
            System.out.println("====================");
            System.out.print("번호를 선택해주세요: ");

            int num = sc.nextInt();

            switch (num) {
                case 1:
                    if (count >= Students.length) {
                        System.out.println("더 이상 학생을 등록할 수 없습니다!");
                        break;
                    }

                    System.out.print("이름 입력: ");
                    String name = sc.next();

                    System.out.print("나이 입력: ");
                    int age = sc.nextInt();

                    System.out.print("수강료 입력: ");
                    int tuitionFee = sc.nextInt();


                    Students[count] = new Students(name, age, tuitionFee);
                    count++;

                    System.out.println(name + "학생을 등록했습니다!!");
                    break;

                case 2: // 학생 삭제
                    if (count == 0) {
                        System.out.println("삭제할 학생이 없습니다!");
                        break;
                    }

                    System.out.println("삭제할 학생 번호를 입력해주세요! (0 ~ " + (count - 1) + "): ");
                    int idx = sc.nextInt();

                    if (idx < 0 || idx >= count) {
                        System.out.println("잘못된 번호입니다!");
                        break;
                    }

                    System.out.println("[" + idx + "] "
                            + Students[idx].name + " 학생을 삭제합니다.");


                    for (int i = idx; i < count - 1; i++) {
                        Students[i] = Students[i + 1];
                    }
                    Students[count - 1] = null;
                    count--;

                    System.out.println("삭제 완료!");
                    break;

                case 3:
                    if (count == 0) {
                        System.out.println("등록된 학생이 없습니다!");
                    } else {
                        System.out.println("===== 학생 목록 =====");
                        for (int i = 0; i < count; i++) {
                            System.out.println("[" + i + "] "
                                    + Students[i].name + " / "
                                    + Students[i].age + "세 / "
                                    + Students[i].tuitionFee + "원");
                        }
                    }
                    break;

                case 4: 
                    System.out.println("프로그램을 종료합니다!");
                    return;

                default:
                    System.out.println("올바른 번호를 선택해주세요!");
            }
        }
    }
}

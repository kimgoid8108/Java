// 1. hello world 출력
// 2. 변수 사용법 [타입 + 변수명]
// 3. 데이터 타입: [기본 + 참조]
// 4. 입력[prompt]


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("첫번째 숫자입력:");
        int c = sc.nextInt();

        System.out.print("두번째 숫자입력:");
        int d = sc.nextInt();

        System.out.println("입력한 숫자는 :" +(c+d));
    }
}
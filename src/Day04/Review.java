package Day04;
        // 카페 키오스크
        // 커피 등록하기 [아아 1500, 라떼 2000, 율피 3500]
        // 커피 주문하기
        // 장바구니 조회
        // 커피 정산하기 [ ~얼마 입니다. 장바구니 리셋됨 ]


import Day03.supermarket.Product;

import java.util.ArrayList;
import java.util.Scanner;

public class Review {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Coffee> coffeeList = new ArrayList<>();
        ArrayList<Coffee> cart = new ArrayList<>();

        while(true) {
            System.out.println("=====카페 키오스크=====");
            System.out.println("1. 커피 등록하기");
            System.out.println("2. 커피 주문하기");
            System.out.println("3. 장바구니 조회");
            System.out.println("4. 커피 정산하기");
            System.out.println("5. 프로그램 종료");
            System.out.println("=====================");

            int num  = sc.nextInt();

            switch (num) {
                case 1:
                    System.out.println("커피 이름을 입력해주세요!");
                    String name = sc.next();

                    System.out.println("커피 가격을 입력해주세요!");
                    int price = sc.nextInt();

                    coffeeList.add(new Coffee(name, price));
                    System.out.println(name + "커피가 등록 되었습니다!");

                    break;

                case 2:
                    if (coffeeList.size() == 0) {
                        System.out.println("등록된 커피가 없습니다!");
                        break;
                    }

                    System.out.println("==== 주문 가능한 커피 목록 ====");
                    for (int i = 0; i < coffeeList.size(); i++) {
                        System.out.print((i + 1) + ". ");
                        coffeeList.get(i).getInfo();
                    }

                    System.out.println("주문할 번호를 입력해주세요!");
                    int pick = sc.nextInt();

                    if (pick < 1 || pick > coffeeList.size()) {
                        System.out.println("잘못된 번호입니다!");
                        break;
                    }

                    Coffee selected = coffeeList.get(pick - 1);
                    cart.add(selected);

                    System.out.println(selected.getName() + " 커피를 장바구니에 담았습니다!");
                    break;

                case 3:
                    cart.forEach((v) -> v.getInfo());
                    Integer sum = cart.stream().map((v) -> v.getPrice()).reduce(0, Integer::sum);
                    System.out.println("총 가격:" + sum + "원");
                    break;

                case 4:
                    int total = cart.stream()
                            .map(v -> v.getPrice())
                            .reduce(0, Integer::sum);

                    System.out.println("총 " + total + "원 결제되었습니다!");
                    cart.clear();
                    System.out.println("장바구니가 초기화되었습니다.");
                    break;

                case 5:
                    System.out.println("프로그램을 종료 합니다!");
                    return;

                    default:
                        System.out.println("번호 입력을 잘못하셨습니다!");



            }
        }
    }
}

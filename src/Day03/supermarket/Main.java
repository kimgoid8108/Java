package Day03.supermarket;


import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Product 클래스
        // name, price
        // while 1. 상품 담기, 2. 상품 전체 조회, 3. 프로그램 종료

        Scanner sc = new Scanner(System.in);
        ArrayList<Product> pocket = new ArrayList<>();

        while(true){
            System.out.println("======상품 프로그램=====");
            System.out.println("1. 상품 담기");
            System.out.println("2. 상품 전체 조회");
            System.out.println("3. 프로그램 종료");
            System.out.println("======================");



            int num  = sc.nextInt();

            switch(num){
                case 1:

                    System.out.print("상품 이름 입력: ");
                    String ProductName = sc.next();

                    System.out.print("상품 가격 입력: ");
                    int ProductPrice = sc.nextInt();

                    pocket.add(new Product(ProductName, ProductPrice));
                    System.out.println("==상품이 담겼습니다!==");
                    break;


                case 2:
                    pocket.forEach((v) -> v.info());
                    Integer sum = pocket.stream().map((v) -> v.getPrice()).reduce(0, Integer::sum);
                    System.out.println("총 가격:" + sum + "원");
                    break;
                case 3:
                    System.out.println("프로그램 종료합니다!");
                    return;

                  default:
                      System.out.println("숫자를 잘못 입력했습니다!");
            }
        }

    }
}

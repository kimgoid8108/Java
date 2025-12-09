package Day04;

import java.util.ArrayList;

public class Cart {

    private ArrayList<Coffee> items = new ArrayList<>();

    // 장바구니에 치킨 추가
    public void add(Coffee coffee) {
        items.add(coffee);
        System.out.println(coffee.getName() + "이(가) 장바구니에 담겼습니다!");
    }

    // 장바구니 출력
    public void printCart() {
        if (items.size() == 0) {
            System.out.println("장바구니가 비어 있습니다.");
            return;
        }

        System.out.println("=== 장바구니 목록 ===");
        for (Coffee c : items) {
            c.getInfo();
        }
        System.out.println("총 금액: " + getTotalPrice() + "원");
    }

    // 전체 금액 계산
    public int getTotalPrice() {
        return items.stream()
                .map(v -> v.getPrice())
                .reduce(0, Integer::sum);
    }

    // 장바구니 비어있는지 체크
    public boolean isEmpty() {
        return items.size() == 0;
    }

    // 장바구니 초기화
    public void clear() {
        items.clear();
        System.out.println("장바구니가 초기화되었습니다!");
    }
}
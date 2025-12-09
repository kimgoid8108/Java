package Day03.supermarket;

import java.util.*;

public class Main1 {
    public static void main(String[] args) {


            Scanner sc = new Scanner(System.in);

            HashMap<Integer, ArrayList<String>> Pocket = new HashMap<>();

        ArrayList<String> ApplePocket = new ArrayList<>();
        ApplePocket.add("아오리 사과");
        ApplePocket.add("부사 사과");
        ApplePocket.add("홍로 사과");

        ArrayList<String> OrangeBasket = new ArrayList<>();
        ApplePocket.add("한라봉");
        ApplePocket.add("레드향");
        ApplePocket.add("천혜향");

        ArrayList<String> BananaBasket = new ArrayList<>();
        ApplePocket.add("긴 바나나");
        ApplePocket.add("짧은 바나나");
        ApplePocket.add("떫은 바나나");


        Pocket.put(1, ApplePocket);
        Pocket.put(2, OrangeBasket);
        Pocket.put(3, BananaBasket);



        System.out.println("바구니를 선택해주세요!");
        int num = sc.nextInt();






        // Arraylist [중복 가능, 순서 있음]
        // HashSet [중복 불가능, 순서 없음]
        // Iterator: 자료를 하나씩 읽어주는 타입


//        Iterator it = test.iterator();
//        while (it.hasNext()) {
//            System.out.println(it.next());
//        }
    }
}

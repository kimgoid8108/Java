package Day04.theory;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Example01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try{
            int a = 10;
            int b = 0;
            int c = a/b;
        } catch(Exception e){
            System.out.println(e);
        }
    }
}

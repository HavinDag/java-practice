package practice01;

import java.util.Scanner;

public class C05Scanner {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Please enter a number!");

        int num = scan.nextInt();
        System.out.println("Result = " + num*num);

    }
}

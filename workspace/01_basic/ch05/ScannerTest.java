package ch05;

import java.util.Scanner;

public class ScannerTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("이름 입력: ");
        String name = scanner.nextLine();

        System.out.print("나이 입력: ");
        int age = scanner.nextInt();

        System.out.print("키 입력: ");
        double height = scanner.nextDouble();

        System.out.printf("입력 결과 - 이름: %s , 나이: %d, 키: %.1f", name, age, height);



    }
}

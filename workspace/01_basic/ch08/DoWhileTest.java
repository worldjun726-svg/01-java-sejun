package ch08;

import java.util.Scanner;

// 카페 메뉴 주문
public class DoWhileTest {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int menu;

        do {
            System.out.println("=== 메뉴 ===");
            System.out.println("1. 아메리카노");
            System.out.println("2. 카페라떼");
            System.out.println("0. 종료");
            System.out.print("메뉴 선택: ");
            menu = scanner.nextInt();

            switch(menu){
                case 1 -> System.out.println("아메리카노를 주문합니다.");
                case 2 -> System.out.println("카페라떼를 주문합니다.");
                case 0 -> System.out.println("프로그램을 종료합니다.");
                default -> System.out.println("잘못된 메뉴입니다. 다시 선택해 주세요.");
            }
            System.out.println();
        } while(menu != 0);
    }
}
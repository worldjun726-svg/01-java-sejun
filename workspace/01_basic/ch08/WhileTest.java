package ch08;

// 1부터 5까지의 합계를 구하시오.
public class WhileTest {
    public static void main(String[] args){
        int i = 1; // 더할 숫자
        int num = 10000; // 마지막 숫자
        int sum = 0; // 합계

        // 반복문 없이 구현
        /*
        sum = sum + i;
        System.out.println("i: " + i + ", sum: " + sum); // 1, 1
        i++; // 2

        sum = sum + i;
        System.out.println("i: " + i + ", sum: " + sum); // 2, 3
        i++; // 3

        sum += i;
        System.out.println("i: " + i + ", sum: " + sum); // 3, 6
        i++; // 4

        sum += i;
        System.out.println("i: " + i + ", sum: " + sum); // 4, 10
        i++; // 5

        sum += i;
        System.out.println("i: " + i + ", sum: " + sum); // 5, 15
        i++; // 6
        */

        // while로 구현
        while(i <= num){
            sum += i;
//            System.out.println("i: " + i + ", sum: " + sum);
            i++;
        }

        System.out.println("1부터 " + num + "까지의 합계: " + sum);

    }
}
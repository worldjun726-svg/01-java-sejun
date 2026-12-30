package ch08;

// 6이 나올때까지 주사위를 던져보자!
public class WhileDiceTest {
    public static void main(String[] args){
        int num = 0; // 주사위 숫자
        int count = 0; // 던진 횟수

        while(num != 6){ // 주사위 숫자가 6이 될때까지
            // 주사위 던지기
            num = (int)(Math.random()*6) + 1;
            count++;
        }

        System.out.println("count: " + count + ", 주사위: " + num);
    }
}
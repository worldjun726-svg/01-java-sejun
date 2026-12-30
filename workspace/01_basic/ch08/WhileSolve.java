package ch08;

// 완성본은 ch08.WhileSolve.java로 작성하세요.
public class WhileSolve {
    public static void main(String[] args) {
        System.out.println("=== [문제 1] while 문으로 1~10 합계 구하기 ===");
        int i = 1;
        int sum = 0;

        // [문제 1] while 문을 사용하여 1부터 10까지의 합계를 sum에 누적하세요.
        // 이곳에 while 문을 작성하세요.
        while(i <= 10){
            sum += i;
            i++;
        }

        System.out.println("1부터 10까지의 합: " + sum); // 55
    }
}
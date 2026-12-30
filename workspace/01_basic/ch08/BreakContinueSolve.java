package ch08;

// 완성본은 ch08.BreakContinueSolve.java로 작성하세요.
public class BreakContinueSolve {
    public static void main(String[] args) {
        System.out.println("=== [문제 1] continue로 3의 배수 건너뛰기 ===");
        // [문제 1] 1부터 10까지 반복하며 3의 배수는 건너뛰고 출력하세요.
        for (int i = 1; i <= 10; i++) {
            // 이곳에 continue 조건을 작성하세요.
            if(i % 3 == 0) continue;
            System.out.print(i + " "); // 1 2 4 5 7 8 10
        }
        System.out.println();

        System.out.println("\n=== [문제 2] break로 합계가 50을 넘는 순간 멈추기 ===");
        int sum = 0;
        int num = 0;
        // [문제 2] 1부터 차례대로 더하다가 sum이 50을 초과하면 반복을 종료하고 num과 sum을 출력하세요.
        for (int i = 1; i <= 100; i++) {
            sum += i;
            num = i;
            // 이곳에 break 조건을 작성하세요.
            if(sum > 50) break;
        }
        System.out.println("마지막 숫자: " + num + ", 누적 합: " + sum); // 마지막 숫자: 10, 누적 합: 55
    }
}
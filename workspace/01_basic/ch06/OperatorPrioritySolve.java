package ch06;

// 완성본은 ch06.OperatorPrioritySolve.java로 작성하세요.
public class OperatorPrioritySolve {
    public static void main(String[] args) {
        System.out.println("=== [문제 1] 괄호로 연산 우선순위 지정 ===");
        // [문제 1] 5 + 3 * 2의 결과가 16이 되도록 괄호를 사용해 수정하세요.
        int result1 = (5 + 3) * 2; // 이 부분을 수정하세요.
        System.out.println("result1: " + result1); // 16

        System.out.println("\n=== [문제 2] 중첩 삼항 연산자 ===");
        int score = 82;
        // [문제 2] 90점 이상 "A", 80점 이상 "B", 그 외 "C"가 되도록 삼항 연산자를 작성하세요.
        String grade = (score >= 90) ? "A" : (score >= 80) ? "B" : "C"; // 이 부분을 수정하세요.
        System.out.println("학점: " + grade); // B

        System.out.println("\n=== [문제 3] 비교 연산자와 논리 연산자 결합 ===");
        int age = 25;
        boolean hasTicket = true;
        // [문제 3] 나이가 19세 이상이면서 티켓을 가지고 있는지(AND) 판별하여 출력하세요.
        boolean canEnter = age >= 19 && hasTicket; // 이 부분을 수정하세요.
        System.out.println("입장 가능 여부: " + canEnter); // true
    }
}


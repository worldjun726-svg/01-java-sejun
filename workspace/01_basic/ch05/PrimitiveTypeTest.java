package ch05;

public class PrimitiveTypeTest {
    public static void main(String[] args){ //main 메서드 : 자바 프로그램의 시작점
        int age; // 1. 변수 선언
        age = 25; // 2. 변수에 값 할당
        System.out.println(age); // 콘솔에 지정한 값을 출력하고 줄 바꿈
        age = 30; // 3. 변수에 값 재할당
        System.out.println(age); // 콘솔에 지정한 값을 출력하고 줄 바꿈

        int score = 100;   // 3. 변수 선언과 동시에 값 할당
        System.out.println(score);

        byte b = 100;
        System.out.println(b);

        short s = 10000;
        System.out.println(s);

        int num = 100000000;
        System.out.println(num);

        long bigNum = 3000000000L; // L을 안붙이면 int로 인식해 에러남
        System.out.println(bigNum);

        double pi = 3.1415926535;
        System.out.println(pi);
        // 반지름이 5인 원의 넓이를 계산해서 출력
        System.out.println(pi * 5 * 5);
        // 반지름이 4인 원의 넓이 계산해서 출력
        System.out.println(pi * 4 * 4);

        float shortPi = 3.14F;     // F 안붙이면 double로 인식해 에러남
        System.out.println(shortPi);

        boolean isGood = true;
        System.out.println(isGood);

        boolean isMan = false;
        System.out.println(isMan);

        char grade = 'A';
        System.out.println(grade);

        // 문자열 : 2글자 이상의 문자들을 저장
        // 큰따옴표에 문자를 묶어서 표현
        String firstName = "멋쟁이";
        String lastName = "사자처럼";
        System.out.println(firstName);
        System.out.println(lastName);
        System.out.println(firstName + " " + lastName); // + = 결합 연산자

        // final = 상수 선언, 상수는 값을 재할당 할 수 없음
        final double PI = 3.1415926535;
        // 반지름이 5인 원의 넓이를 계산해서 출력
        System.out.println(PI * 5 * 5);
        // 반지름이 4인 원의 넓이 계산해서 출력
        System.out.println(PI * 4 * 4);




    }
}


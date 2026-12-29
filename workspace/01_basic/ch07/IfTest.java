package ch07;

public class IfTest {
    public static void main(String[] args){
        int num = 23;

        // 입력한 숫자가 3의 배수일 경우 "3의 배수입니다."를 출력하고
        // 3의 배수가 아닌 경우 "3의 배수가 아닙니다."를 출력하세요.
//        if(num % 3 == 0){ // 3의 배수인 경우
//            System.out.println(num + ": 3의 배수입니다.");
//        }
//        if(num % 3 != 0){ // 3의 배수가 아닌 경우
//            System.out.println(num + ": 3의 배수가 아닙니다.");
//        }

//        if(num % 3 == 0){ // 3의 배수인 경우
//            System.out.println(num + ": 3의 배수입니다.");
//        }else{ // 3의 배수가 아닌 경우
//            System.out.println(num + ": 3의 배수가 아닙니다.");
//        }

        // 3의 배수가 아닐 경우 홀수, 짝수 여부를 출력한다.
//        if(num % 3 == 0){ // 3의 배수인 경우
//            System.out.println(num + ": 3의 배수입니다.");
//        }else{ // 3의 배수가 아닌 경우
//            if(num % 2 == 0){
//                System.out.println(num + ": 짝수입니다.");
//            }else{
//                System.out.println(num + ": 홀수입니다.");
//            }
//        }

        if(num % 3 == 0){ // 3의 배수인 경우
            System.out.println(num + ": 3의 배수입니다.");
        }else if(num % 2 == 0){ // 2의 배수인 경우
            System.out.println(num + ": 짝수입니다.");
        }else{
            System.out.println(num + ": 홀수입니다.");
        }

    }
}
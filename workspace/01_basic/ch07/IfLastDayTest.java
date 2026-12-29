package ch07;

// 입력받은 월(month)의 마지막 날짜를 출력하세요.(윤달은 계산하지 않음)
public class IfLastDayTest {
    public static void main(String[] args){
        int month = 9;

        // v03 리팩토링
        if(month == 2){
            System.out.println(month + "월의 마지막 날은 28일 입니다.");
        }else if(month == 4 || month == 6 || month == 9 || month == 11){
            System.out.println(month + "월의 마지막 날은 30일 입니다.");
        }else{
            System.out.println(month + "월의 마지막 날은 31일 입니다.");
        }

        // v02로 리팩토링
        if(month == 1 || month == 3 || month == 5 || month == 7 || month == 8 || month == 10 || month == 12){
            System.out.println(month + "월의 마지막 날은 31일 입니다.");
        }else if(month == 4 || month == 6 || month == 9 || month == 11){
            System.out.println(month + "월의 마지막 날은 30일 입니다.");
        }else{
            System.out.println(month + "월의 마지막 날은 28일 입니다.");
        }

        // v01
        if(month == 1){
            System.out.println(month + "월의 마지막 날은 31일 입니다.");
        }else if(month == 2){
            System.out.println(month + "월의 마지막 날은 28일 입니다.");
        }else if(month == 3){
            System.out.println(month + "월의 마지막 날은 31일 입니다.");
        }else if(month == 4){
            System.out.println(month + "월의 마지막 날은 30일 입니다.");
        }else if(month == 5){
            System.out.println(month + "월의 마지막 날은 31일 입니다.");
        }else if(month == 6){
            System.out.println(month + "월의 마지막 날은 30일 입니다.");
        }else if(month == 7){
            System.out.println(month + "월의 마지막 날은 31일 입니다.");
        }else if(month == 8){
            System.out.println(month + "월의 마지막 날은 31일 입니다.");
        }else if(month == 9){
            System.out.println(month + "월의 마지막 날은 30일 입니다.");
        }else if(month == 10){
            System.out.println(month + "월의 마지막 날은 31일 입니다.");
        }else if(month == 11){
            System.out.println(month + "월의 마지막 날은 30일 입니다.");
        }else if(month == 12){
            System.out.println(month + "월의 마지막 날은 31일 입니다.");
        }
    }
}
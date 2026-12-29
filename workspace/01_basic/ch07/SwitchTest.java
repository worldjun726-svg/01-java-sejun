package ch07;

// 입력받은 월(month)의 마지막 날짜를 출력하세요.(윤달은 계산하지 않음)
public class SwitchTest {
    public static void main(String[] args){
        int month = 9;

        // v03 리팩토링
        switch(month){
            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println(month + "월의 마지막 날은 30일 입니다.");
                break;
            case 2:
                System.out.println(month + "월의 마지막 날은 28일 입니다.");
                break;
            default:
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
                break;
        }


        // v02 리팩토링
        switch(month){
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println(month + "월의 마지막 날은 30일 입니다.");
                break;
            case 2:
                System.out.println(month + "월의 마지막 날은 28일 입니다.");
                break;
        }

        // v01
        switch(month){
            case 1:
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
                break; // switch 구문을 빠져 나감
            case 2:
                System.out.println(month + "월의 마지막 날은 28일 입니다.");
                break;
            case 3:
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
                break;
            case 4:
                System.out.println(month + "월의 마지막 날은 30일 입니다.");
                break;
            case 5:
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
                break;
            case 6:
                System.out.println(month + "월의 마지막 날은 30일 입니다.");
                break;
            case 7:
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
                break;
            case 8:
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
                break;
            case 9:
                System.out.println(month + "월의 마지막 날은 30일 입니다.");
                break;
            case 10:
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
                break;
            case 11:
                System.out.println(month + "월의 마지막 날은 30일 입니다.");
                break;
            case 12:
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
                break;

        }
    }

}
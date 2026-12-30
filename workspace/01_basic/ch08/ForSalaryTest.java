package ch08;

// 첫달에 1원을 받고 매달 두배씩 받을 때
// 3년째 되는 달에는 얼마를 바는가
public class ForSalaryTest {
    public static void main(String[] args){
        long salary = 1; // 월급

        for(int month = 2; month < 36; month++){
            salary *= 2;
            System.out.println(month + "개월차 급여: " + salary);
        }

        System.out.println("3년째의 급여: " + salary);
    }
}

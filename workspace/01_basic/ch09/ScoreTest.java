package ch09;

// 국어, 영어, 수학 점수를 이용해서 총점과 평균을 계산하시오.
public class ScoreTest {
    public static void main(String[] args) {
        // 하루의 성적
        int haruKor = 100; // 국어
        int haruEng = 90; // 영어
        int haruMath = 85; // 수학

        // 나무의 성적
        int namuKor = 90;
        int namuEng = 80;
        int namuMath = 75;

        // 각 학생의 총점과 평균 출력
        int haruSum = haruKor + haruEng + haruMath; // 총점
        double haruAvg = haruSum / 3.0; // 평균
        // haruAvg = Math.round(haruAvg); // 평균(소수 첫째자리 반올림, 92)
        // haruAvg = Math.round(haruAvg * 10) / 10.0; // 평균(소수 둘째자리 반올림, 91.7)
        System.out.println("하루의 총점 = " + haruSum);
        System.out.println("하루의 평균 = " + haruAvg);

        int namuSum = namuKor + namuEng + namuMath; // 총점
        double namuAvg = namuSum / 3.0; // 평균
        System.out.println("나무의 총점 = " + namuSum);
        System.out.println("나무의 평균 = " + namuAvg);

        // 반 총점과 평균 출력
        int totalSum = haruSum + namuSum;
        double totalAvg = totalSum / (3 * 2.0);
        System.out.println("전체 총점 = " + totalSum);
        System.out.println("전체 평균 = " + totalAvg);
    }
}

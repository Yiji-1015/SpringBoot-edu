package oneday;

public class 기본문법_연산자 {
    // main 엔터 > 인텔리제이에서 자동으로 메인 기능 만들어 줌
    public static void main(String[] args) {
        // 산술 연산자
        int a = 10;
        int b = 3;
        // ctrl + alt + l = 자동 줄 정렬 (코드 가독성좋게 다듬기)
        System.out.println(a + b); // 더하기
        System.out.println(a - b); // 빼기
        System.out.println(a * b); // 곱하기
        System.out.println(a / b); // 나누기에서 몫 정수만 살려두고 소수점 아래 모두 버리기
        System.out.println(a % b); // 나누기에서 몫 정수를 제거하고 소수점 숫자들만 표기

        // 증감연산자
        int x = 5;
        x++; // x = x+1과 동일 (x=6)

        int y = 5;
        ++y; // y=6과 동일

        int s = 5;
        int c = s++;
        // 후위연산자: 일단 c에 s를 담는다. 그 다음 S에 +1을 한다
        // 결과: c=5, s=6

        int t = 5;
        int d = ++t; // 전위연산자
        // 1번 t에게 우선 +1을 해주기
        // 2번 6이 된 t를 d에 담는다.
        // 우선 t에 +1을 진행한다. 그 다음 d에 +1이 된 t의 값을 제공한다.
        // 결과: t = 6, d = 6


        System.out.println(a > b);
        System.out.println(a < b);
        System.out.println(a >= 10);
        System.out.println(a <= 9);
        System.out.println(a == 10);
        System.out.println(a != 10);

        // = 는 대입, ==는 비교
        // =는 영어로 equal, ==는 영어로 equals

        boolean t_2 = true;
        boolean f_2 = false;
        //      t_2       &&          f_2
        //  여기도 true  양쪽모두      여기도 true 일 때 결과가 true 이다
        System.out.println(t_2 && f_2);
        System.out.println(t_2 || f_2); // 둘 중 하나만 true여도 true
        System.out.println(!t_2); // true를 false로 변경해버리는 표기법
    }
}

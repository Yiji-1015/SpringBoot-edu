package twoday;

/** javaDocs - 클래스나 기능을 설명할 때 사용하는 주석 구문
 * - 추후에 구현해야하는 미완성된 기능이 하나라도 있으면 추상클래스
 * - 그럴듯한 형태만 존재하는 코드들, 완벽하게 구현되지 않은 .java 파일
 * private protected 와 같은 접근제어자 사용 불가
 */



public abstract class 추상클래스 {
    private String 이름;
    // 기능1번은 반환할 데이터 없고, 맨 뒤에 중괄호 있어서 완성된 기능
    private int 나이;
    public void 기능1번(){};
    // 기능 2번은 abstract = 추후 구현해야 할 기능이다 라는 표기
    public abstract void 기능2번();

    // 나중에 기능4번 구현할 때 반환자료형으로 String, 매개변수로는 숫자데이터 하나 들어오는 기능 구현해야 함
    public abstract String 기능4번(int a);

    // abstract는 class + interface의 혼합으로 상황에 따라 사용
}

/*
1996년 자바 처음 만들 때부터 class interface abstract가 존재

class   C++에서 그대로 가져온 객체 단위
interface   C++ 다중상속 버그를 피하려고 만든 대안

보통은 class와 interface만 사용해도 충분함
 */

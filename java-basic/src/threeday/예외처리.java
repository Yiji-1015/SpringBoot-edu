package threeday;


/*
try - 예외가 발생할 수 있는 코드
catch - 예외가 발생했을 때 처리하는 코드 (종류별로 여러 개 작성 가능)
finally - 예외 발생 여부와 상관없이 바로 실행

throw, throws
 */

public class 예외처리 {
    // try-catch-finally 예제 구분 기능
    public void method1() {
        try {
            int result = 10/0;
            System.out.println("나누기 한 숫자의 결과: "+result);
        } catch (ArithmeticException e) {
            System.out.println("0으로는 숫자를 나눌 수 없습니다.");
            System.out.println("문제가 되는 구문 상황: "+e);
        } finally {
            System.out.println("프로그램을 종료합니다.");
        }

        /*
        0으로 숫자를 나눌 수 없다는 예외 구문 발생
        Exception in thread "main" java.lang.ArithmeticException: / by zero
            at threeday.예외처리.method1(예외처리.java:15)
            at threeday.예외처리.main(예외처리.java:21)
         */
    }
    // main 실행 구문 (일시적으로 사용하기 위한 구문, 실제로는 이렇게 x)

    // catch 순서 규칙 예제 구문 기능
    public void method2(){
        try{
            /*
            문제가 발생할 구문을 시도할 것이다.
            문제가 발생하지 않고 정상적으로 실행될 경우 catch 구문을 무시하게 되며,
            만일 아래에 finally 구문이 존재한다면 finally 구문을 실행한 후
            try{}catch{}finally{}를 탈출하게 된다
             */
        } catch (ArithmeticException e) {
            throw new ArithmeticException(e);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        } catch (Exception e){
            // 개발자가 예기치 못한 문제 처리
        } finally {
            // 프로그램 종료나 자동저장 등
        }
            // 구문은 try를 작성했으면 반드시 최초 1회는 무조건 존재해야하며, 개수는 무제한적으로 작성할 수 있다.
            // 가장 상세한 익셉션 구문부터 광범위한 익셉션 구문 순으로 작성
            // 개발자가 얘기치 못한 문제를 e 변수에 담아 개발자의 log 서버에 기록한 후, 개발자는 예외 상황을 해결하고 추후 프로젝트 업데이트 기간에 해결한 예외 상황을 포함하여 배포한다

            // 작성 필수적이지 않지만, try-catch의 맨 마지막 구문에 위치해야 함
            // 실행한 결과 맨 마지막에 무조건 호출해야 하는 기능들 작성
            // 프로그램 종료나 자동저장 등
        }

    public static void main(String[] args) {
        예외처리 ex = new 예외처리();
        ex.method1();
    }
}

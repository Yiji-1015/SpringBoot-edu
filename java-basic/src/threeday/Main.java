package threeday;

public class Main {
    public static void main(String[] args) {
        try{
            t.checkAge(20);
            t.checkAge(-5);
        } catch (Exception e){
            // 프로그램을 중지하거나 종료되지 않도록 예외발생으로 메시지 넘겨 처리
            // log - 실시간으로 특정 파일에 소비자가 접속~퇴장하는 것까지 모든 것을 기록할 수 있고,
            // system 구문보다 메모리를 적게 사용하고 속도가 빠름
            // set log
            System.out.println("예외발생: "+e.getMessage());
        }
        /*
        python의 경우 try-finally 작성한다면 catch는 생략가능하지만 자바는 불가, 무조건 catch 써줘야 함
         */

    }

}

package twoday.practice_one;

public class 구글계정 {
    private String 이름;
    private String 이메일;
    private String 비밀번호;

    public 구글계정() {}

    public 구글계정(String 이름, String 이메일, String 비밀번호) {
        this.이름 = 이름;       // 외부에서 받은 "김철수"를 내 필드에 저장!
        this.이메일 = 이메일;   // 외부에서 받은 이메일을 내 필드에 저장!
        this.비밀번호 = 비밀번호; // 외부에서 받은 비밀번호를 내 필드에 저장!
    }

    public String get이름() {
        return 이름;
    }

    public String get이메일() {
        return 이메일;
    }

    public String get비밀번호() {
        return 비밀번호;
    }

    public void set이름(String 이름) {
        this.이름 = 이름;
    }

    public void set이메일(String 이메일) {
        this.이메일 = 이메일;
    }

    public void set비밀번호(String 비밀번호) {
        this.비밀번호 = 비밀번호;
    }

    // 로그인 메서드
    public void 로그인(){
        System.out.println(이름+"님이 구글에 로그인했습니다.");
    }
}

package twoday.practice_one;

// 지메일 담당자가 해야 할 기능 목록
public interface 지메일기능 {
    void 메일보내기(String 받는사람, String 내용);
    void 받은메일확인();
}

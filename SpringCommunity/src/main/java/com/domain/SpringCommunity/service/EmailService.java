package com.domain.SpringCommunity.service;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;


@Service
@RequiredArgsConstructor
public class EmailService {
    private final JavaMailSender javaMailSender;

    private final Map<String, String> 인증번호저장소 = new HashMap<>();

    public String 인증번호생성(){
        Random random = new Random(); // Random 이라는 기능을 random이라는 명칭에 담아서 사용

        /*
        StringBuilder = 숫자나 글자들을 한 글자씩 이어붙일 문자열 조립용 개체
        String은 값을 합칠 때마다 새 객체가 생겨서 비효율적이라, 여러 번 이어붙일 땐 StringBuilder를 사용
         */
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append((char)(random.nextInt(26) + 97));
        }
        return sb.toString(); // 반복이 모두 끝나면 sb에 쌓인 6개의 숫자를 문자열로 보내 반환
    }
    public void 인증번호발송(String email){
        String 인증번호 = 인증번호생성();

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(email);
        message.setTo("[회사이름] 이메일 인증번호 입니다.");
        message.setText("인증번호는 ["+인증번호+"]입니다. 회원가입 화면에 입력해주세요.");
        javaMailSender.send(message);
        인증번호저장소.put(email, 인증번호);
    }
    public boolean 인증번호확인(String email, String userInputCode){
        String 저장된인증번호 = 인증번호저장소.get(email);
        if (저장된인증번호 == null) return false;

        boolean 일치 = 저장된인증번호.equals(userInputCode);
        if (일치) 인증번호저장소.remove(email);
        return 일치;
    }
}

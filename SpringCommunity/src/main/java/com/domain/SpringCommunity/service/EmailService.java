package com.domain.SpringCommunity.service;

import lombok.RequiredArgsConstructor;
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
}

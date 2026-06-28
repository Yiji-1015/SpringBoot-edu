package com.example.blog_website.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "members")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Member {
    /*
    db나 entity에서 컬럼명칭은 최대한 상세히 작성

    snake_case 중간에 언더바로 단어 구분
    camelCase 첫 단어 소문자 이후 대문자로 단어들 구분
    PascalCase 첫 단어 대문자 이후 시작하는 모든 첫 단어 대문자로 구분
    kebab-case 글자 사이에 하이픈이 꼬치에 꽂힌 케밥처럼 보인다

    DB는 대소문자 구분 없기 때문에 _로 구분하여 단어를 구분
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long member_id; // id = 가입한 순서, 게시물을 작성한 순서
//    primary 키를 String이나 Long과 같이 객체형태로 작성하는 이유
//    사이트에 아무거나 입력했을 때 존재하지 않는 상품이라고 표기가 되도록 하기 위함임
//    int long과 같은 숫자타입은 null 값을 0으로 변환하여 사용 > 000000000은 존재하지 않는 상품번호가 맞는데 0번째 존재하는 상품으로 이동하게 됨
//    유저번호조회 -> 1234566 번호는 존재하지 않는 가입되지 않는 유저 번호는 자동으로 0번 유저가 조회되는 현상이 발생할 수 있다.

//    private int member_id;

    private String member_username; // 아이디
    private String member_password;
    private String member_email;
}

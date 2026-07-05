package com.example.mybatis_blogwebsite.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Users {
    // mybatis에서도 @Id와 @GenerType을 지정해 주는 것이 좋다.
    // 회원가입해서 유저 등록을 하지 않기 때문에 생략함, 추후 추가해야 함

    private Long id;
    //되도록 카멜케이스 스네이크케이스 상관없이 sql에 작성한 컬럼명과 일치하게 작성
    private String name;
    private String email;
}

/*
개발자가 파일만드는 순서
1. sql 생성 (단, mysql이나 postgresql 자체 sql에서 create문을 작성해 주면 .sql 파일은 만들 필요 없다.
springboot에서 테이블생성까지 하고싶다면 .sql 생성해주는 것이 맞음

2. dto 생성
3. mapper.java 생성 - 회사에서 보통 pm 위치에서 사용할 기능의 명칭까지 모두 지정
반환할 메서드 타입 자료형까지 모두 지정
백엔드가 할 일: mapper.xml 생성 (없을 경우, 하지만 대부분 회사는 만들어놓은 xml이 있다.)

일반적으로 Service.java에서 보완할 로직에 코드 몇 줄 추가

4. mapper.xml 생성하러 가기 (없을경우)

5. service.java 생성하러 가기

6. controller 연결하러 가기
만약 조직적으로 팀 안에서 작업을 한다면 대부분의 회사에서는 xml, dto, controller 모두 만들어진 상태
- service에서 메서드를 추가하거나, 기능 수정
 */
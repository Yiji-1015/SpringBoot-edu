package com.example.blog_website.model.entity;

import jakarta.persistence.*;


// 우리는 데이터베이스에서 테이블을 생성할 때 각 컬럼의 도메인을 지정할 수 있다.
   /*
   도메인 예시 1
   - title column의 도메인 -> 최대 100자인 문자열, 빈 값 허용 불가
   - content 컬럼의 도메인 -> 글자수가 굉장히 긴 텍스트, 빈 값 허용 불가
   - gender 컬럼의 도메인 -> Y 또는 N만 들어갈 수 있음
   - id 컬럼의 도메인 -> 자동으로 순번이 증가하며, 기본키 지정

   도메인 예시 2
   - www.google.com 같은 웹사이트 주소 이름
   - IP주소(123, 456, 789) 대신에 사람이 기억하기 쉬운 이름을 붙인 것

   도메인 에시 3
   - 소프트웨어가 다루는 비즈니스 영역/업무 개념 그 자체
   - 쇼핑몰 웹사이트 -> 주문 상품 결제 회원이 이 회사의 메인 도메인

   - 어떤 범위/영역을 나타낸다는 느낌이 정의되어 있는 상태
    */

@Table(name = "example_table")
public class 엔티티 {
    /*
    @Id
    이 필드가 테이블의 기본키라고 선언하는 어노테이션
    모든 테이블 클래스에는 기본키가 지정되어 있는 컬럼이 하나씩 있어야 한다.
    기본키 = 각 행(row)을 구분하는 유일한 값 (중복 불가, null 불가가 자동으로 세팅되므로, @Column으로 지정하지 않아도 자동 설정된다)
    한 테이블에서 기본키는 원칙적으로 1개만 지정

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    - 이 컬럼의 값을 누가 생성할지 지정하는 어노테이션
    IDENTITY 자동생성 방식 지정
    AUTO_INCREMENT와 동일한 형태로 사용되어지며,
    만약 INSERT INTO 데이터를 추가할 때 자동 순번 매김이 아니라 개발자가 만들어놓은 형태의 순번매김의 경우 @GeneratedValue를 사용하지 않으며,
    개발자가 만들어놓은 형태의 순번 매김을 따로 연결하여 사용해야 한다.
    연결해서 추가하는 방식은 service 로직에서 추가한다.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long 순번;
    /*
    아래와 같이 순번_2를 작성하는데 문제가 없지만, 실행할 때는 에러가 발생하며 동작하지 않는다. (JPA/Hibernate 규칙 위반)

    @EmbeddedId 나 @IdClass
    이 2가지를 상황에 따라 사용하면 필드에 @Id를 여러 번 붙이는 게 허용
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long 순번_2;

    // 우리는 데이터베이스에서 테이블을 생성할 때 각 컬럼의 도메인을 지정할 수 있다.
    /*
    자바에서 entity로 테이블을 생성할 때 각 컬럼의 도메인을 설정하는 방법
    @Column
    필드위에 붙여서 그 필드가 만들어질 DB 컬럼의 세부 규칙을 정하는 어노테이션

    @Column 내에서 자주 쓰는 속성들
    속성                  의미                                   예시
    name                자바에서 사용할 필드 이름과 DB에서 사용할    name="post_title"
                        필드 이름을 다르게 지정할 때 사용
    nullable            null 허용 여부(기본값 true)              nullable = false -> 필수로 데이터 존재해야 함
    length              문자열 길이 제한(기본값 255)              length = 100
    unique              컬럼 세로 한 줄에서 중복값 허용 안 함       unique = true
    columnDefinition    SQL 타입을 직접 지정                     columnDefinition = "TEXT"
    updatable           수정 가능 여부                           updatable= false

    DB 회사마다 다르게 설정하는가? YES
    위에 작성한 속성명칭을 각 sql마다 다르게 작성될 일은 없음.
    위에 작성한 속성명칭은 JPA에서 지정하여 만든 속성이기 때문

    개발자: nullable = false 라고 자바 코드 작성함

    Hibernate : DB 종류를 보고 알아서 SQL 문법에 맞게 번역을 해서 사용

    MySQL       NOT NULL
    Oracle      NOT NULL
    H2          NOT NULL
    PostgreSQL  NOT NULL
    와 같이 대부분의 속성이 같으나, columnDefinition 속성의 경우 DB마다 다르게 세팅

    MySQL H2 PostgreSQL
    @Column(columnDefinition = "TEXT")

    Oracle은 TEXT 타입이 없고 대신 CLOB을 사용한다.
    @Column(columnDefinition = "CLOB")

    MySQL은 큰 텍스트일 때 LONGTEXT와 같이 사용하기도 한다.
    @Column(columnDefinition = "LONGTEXT") 최대 GB 42억자 까지 저장 가능

     */

    // 컬럼이름1번 컬럼의 경우 100자 제한이고, 제목이 비면 DB에 저장 불가
    @Column(nullable = false, length = 100)
    private String 컬럼이름1번;
    // 컬럼이름2번 컬럼의 경우 글자수는 255로 기본값제한을 두며, 빈 값 금지
    // TEXT로 지정하는 순간 length = 255의 기본값 제한은 자동으로 해지되며 최대 6만 5천자까지 지정 가능한 범위로 늘어나게 됨
    // 컬럼 속성을 지정하지 않으면 데이터 타입에 따라 컬럼이 숫자형인지 문자형인지 지정
    @Column(nullable = false, columnDefinition = "TEXT")
    private String 컬럼이름2번;
    // @Column 없을 때 기본값으로 지정되어지는 속성 형태
    // 컬럼명 자바에서 설정한 변수 이름을 그대로 사용
    // 타입 String으로 지정되어 있기 때문에 varchar
    // nullable true unique false updatable true (빈 값 허용 중복 허용 수정 가능)
    private String 컬럼이름3번;
}

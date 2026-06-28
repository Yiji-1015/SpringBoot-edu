// package = 자바 언어 차원의 개념
// 클래스들을 논리적으로 그룹화 하는 코드 단위
// 클래스가 어떤 폴더에 위치하는지 주소 역할을 한다.
// 같은 이름의 클래스라도 폴더 위치 경로가 다르면 다른 파일로 구분됨
// 맨 위에 이 클래스 파일은 어디에 위치한 파일인지 표기

package com.example.blog_website.model.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
/*
lombok이라는 라이브러리에서 위 방법은 특정 도구들을 하나하나 가져와서 현재 .java 파일에서 사용하겠다.
 */

import jakarta.persistence.Id;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Post {
//    만약 위에 @Getter @Setter 등 구문을 작성할 수 있는 lombok이 없으면 /**/ 안에 있는 코드를 개발자가 매번 직접 작성해야 함
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String content;

    /*
    public Post() {
    }
    public Post(Long id, String title, String content) {
        this.id = id;
        this.title = title;
        this.content = content;
    }
    public Long getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public String getContent() {
        return content;
    }
    public void setId(Long id) {
        this.id = id;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    public void setContent(String content) {
        this.content = content;
    }
    */
}

// entity = 폴더에 존재하는 객체 파일의 경우 Create Table을 위한 용도로, 자바에서 테이블 생성부터 도메인 설정까지 모두 다 할 수 있다

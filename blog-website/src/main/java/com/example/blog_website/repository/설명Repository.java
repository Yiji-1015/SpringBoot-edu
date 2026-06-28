package com.example.blog_website.repository;

import com.example.blog_website.model.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface 설명Repository extends JpaRepository<Post, Long> {
/*
SpringBoot JPa에서 기본적으로 제공

JPaRepository<entity 자바 클래스 명칭, primary key 타입>

설명Repository.java 안에서 개발자가 작성하지 않아도 service에서 사용할 수 있도록 JpaRepositroy에 내장되어있는 기본 지능들

save(entity.java) 저장/수정 기능 (id가 존재하면 update)
INSERT INTO entity.java VALUES()

findAll         전체 조회
SELECT * from entity.java

findByID(id)    단건 조회 Optional<T> 반환
deleteByID(id)  id로 삭제
와 같은 기본 제공 메서드가 굉장히 많이 존재

이외 추가적으로 작성하고자 하는 메서드는 기본형태를 수정해서 사용
 */
    List<Post> findByTitle(String title);
    // SELECT * FROM posts WHERE title = ?; 형태의 SQL문이 findBy where로 찾을 컬럼 이름
//    @Query("SELECT * FROM posts")
//    List<Post> 내가만든기능():
}

// sql에 신경쓰지 않고 빠르게 프로젝트 만들고 싶을 경우 JPA 추천, sql부터 하나하나 세부적으로 프로젝트 만들고 싶을 경우 mybatis 추천
package com.example.mybatis_blogwebsite.controller;

import com.example.mybatis_blogwebsite.service.PostService;
import com.example.mybatis_blogwebsite.dto.Post;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

// controller.HtmlController
@Controller
@RequiredArgsConstructor
public class HtmlController {

    private  final PostService postService;

    @GetMapping
    // springframework.ui.Model
    public String 메인페이지(Model model){
        model.addAttribute(
                "posts",
                postService.모두조회()
        );
        return "index";
    }

    /*
    <a herf = "/posts/new">
        <button type="button">새 글쓰기</button>
    </a>
    여기까지는 html ~ controller 흐름 연결
    백엔드 연결은 dto > mapper.java > mapper.xml > service.java > controller.java
    처음부터 진행할때는 위와 같은 형태로 작업하나, 이후부터는 본인이 필요한 상황에 따라 알아서 작업을 진행
     */
    @GetMapping("posts/new")
    public String 글쓰기폼(){
        // 새 글쓰기를 클릭했을 때
        // src/main/resources/templates/new.html 화면에 보여줌
        return "new";
    }

    @PostMapping("api/posts/new")
    public String 글작성기능(Post post) {
        postService.글쓰기(post);
        return "redirect:/";
        //만약 글작성을 완료하고 다시 글쓰기 페이지로 이동시키고 싶다면 "redirect:/new"를 작성하는 것이 아니라
        // "redirect:/api/posts/new"처럼 new.html을 볼 수 있는 주소를 작성해주어야 한다.
    }

    @GetMapping("/posts/{id}/edit")
    public String 수정폼(@PathVariable Long id, Model model) {
        model.addAttribute("post", postService.아이디조회(id));
        return "edit";
    }

    @PostMapping("/posts/{id}/edit")
    public String 글수정기능(@PathVariable Long id, Post post) {
        post.setId(id);
        postService.수정하기(post);
        return "redirect:/";
    }

    @PostMapping("/posts/{id}/delete")
    public String 글삭제기능(@PathVariable Long id) {
        postService.삭제하기(id);
        return "redirect:/";
    }

/*
@PathVariable Long id
- URL 경로에 포함된 값을 메서드 파라미터로 받아올 때 사용하는 어노테이션

위 코드에서 /posts/1/delete로 요청하면 id에 1이 담겨서 전달됨
@PathVariable Long id
위의 경우 id 값을 필수로 전달받아야 하는 주소

아래의 경우 id 값을 생략해서 프론트엔드로 전달받는 주소
- 만약 프론트엔드에서 클릭한 데이터가 null일 경우 service에서 알아서 처리
 */


/*
HTTP Method

GET
- 용도: 리소스 조회(데이터 가져오기)
- 특징: 서버 상태를 변경하지 않음(안전)
- 여러 번 처리해도 결과 동일
- 웹 페이지 접속, 게시글 목록 조회
    로그인의 경우 회사마다 방향성이 달며, GET을 사용하는 회사도 존재
    1. 예전 시스템으로 사용할 때
    2. OAuth 인증 흐름: 소셜 로그인(구글, 카카오 등)에서는 인증코드를 주고받을 때 비밀번호가 아니라 임시 토큰/코드 만 오가므로 단순히 주고받는 용도에서 사용

POST
- 용도: 새로운 리소스 생성, 데이터 제출
- 특징: 서버 상태를 변경함
- 예시: 회원가입, 게시글 작성, 로그인

PUT
- 용도: 리소스 전체 수정(덮어쓰기와 같이 수정작업 진행_
- 특징: 지정한 리소스를 통째로 교체
- 같은 요청을 여러 번 보내도 결과 동일
- 사용자 프로필 전체 정보 업데이트

PATCH
- 용도: 리소스의 일부만 수정
- 수정이 필요한 필드만 부분적으로 변경
- 비밀번호만 수정, 배송지만 수정 등 특정 목적을 가지고 부분적으로 수정할 때

DELETE
- 용도: 리소스 삭제
- 다만 실제로 삭제하는 회사는 없고,, 컬럼에서 hide시킴
보통은 PATCH나 PUT을 이용하여 소비자에게 제거된 것처럼 보이게 처리

HEAD
- 용도: GET과 동일하지만 응답 본문(body) 없이 헤더만 받음
- 예시: 리소스 존재 여부나 메타 데이터만 확인할 때 사용

OPTION
- 용도: 서버가 지원하는 메서드나 CORS 설정 확인
 */
}
package com.example.mybatis_blogwebsite.Controller;

import com.example.mybatis_blogwebsite.dto.Post;
import com.example.mybatis_blogwebsite.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
/*
백엔ㄷ 개발자는 @Controller를 쓸 일이 거의 없다.
@RestController 주로 사용한다.
html css js 관리할 일이 없기 때문에, 프론트엔드에 개발자들끼리 약속한 api 경로로 데이터 전달해주면 됨

초보 개발자
a-z 다 만든다음에 잘 되는지 확인
1. Database - springboot 연결이 잘 되었는지 아래와 같은 방법으로 확인

2. controller 와 index.html을 연결해서 데이터를 프론트엔드 코드로 전달하여 Controller - index.html 연결간의
변수이름 작성을 잘못하지는 않았는지와 같은 문제를 확인하며 에러를 해결할 수 있다.
 */
@RestController
@RequestMapping("api/posts") // 하위 url 경로 맨 앞에는 무조건 api/posts를 붙인 상태가 됨
@RequiredArgsConstructor
public class ApiController {
    private final PostService postService;

    @GetMapping
    public List<Post> apiGetAllPosts() {
        return postService.모두조회();
    }

}

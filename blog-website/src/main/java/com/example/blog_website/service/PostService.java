package com.example.blog_website.service;

import com.example.blog_website.model.entity.Post;
import com.example.blog_website.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
/*
public PostRepository postRepository;
public PostService(PostRepository postRepository){
    this.postRepository = postRepository;
}
를 Lomnok에서 대신 대체하여 사용할 수 있음
 */

public class PostService {
    // final = 상수 한 번 값을 할당하면 변경 불가능한 변수를 만드는 키워드
    // postRepository 현재 PostRepository에 내장되어 있는 데이터 이외 다른 데이터를 현재 service에서 추가할 수 없는 상태
    // DB 관련된 것을 PostRepository.java에 코드를 기입해놓았고 PostRepository에 무언가를 추가하고 싶다면 거기 가서 추가할 것
    private final PostRepository postRepository;

    public List<Post> 모든게시물가져오기(){
        return postRepository.findAll();
    }
}

package com.example.mybatis_blogwebsite.service;

import com.example.mybatis_blogwebsite.dto.Post;
import com.example.mybatis_blogwebsite.mapper.PostMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {
    // postMapper라는 공간을 생성한 상태
    private final PostMapper postMapper;
    /*
    @RequiredArgsConstructor를 작성하지 않으면

    이 클래스가 갖고있는 필드와 생성자가 파라미터로 받은 값을 지정
    파라미터로 들어온 값을 클래스 필드에서 사용할 수 있도록 설정
     */

    public List<Post> 모두조회() {
        return postMapper.모두조회();
    }
}


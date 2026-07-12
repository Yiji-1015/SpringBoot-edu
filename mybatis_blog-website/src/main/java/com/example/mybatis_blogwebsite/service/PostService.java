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

    public void 글쓰기(Post post){
        // 비공개 설정과 같은 글쓰기 작업을 할 경우 서비스 내부 로직에 코드를 상세히 기입한다.
        // 현재는 단순 글쓰기 저장 정도만 확인하기 때문에 코드가 간결한 것
        postMapper.글쓰기(post);
    }

    public Post 아이디조회(Long id){
        return postMapper.아이디조회(id);
    }

    public void 수정하기(Post post) {
        postMapper.수정하기(post);
    }

    public void 삭제하기(Long id) {
        postMapper.삭제하기(id);
    }


/*
일반적인 수정 API 패턴
PUT/posts/{id}
Body :

명시적으로 프론트엔드에서 전달받은 데이터를 자바에서 한번 더 확인하는 로직을 작성하고 외부 문제와 별개로 수정한 번호의 데이터가 수정될 수 있도록 자바에서 한번 더 보안 처리
 */
}



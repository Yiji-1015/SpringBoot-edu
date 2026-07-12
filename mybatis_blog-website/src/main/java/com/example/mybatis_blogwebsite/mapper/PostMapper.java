package com.example.mybatis_blogwebsite.mapper;

import com.example.mybatis_blogwebsite.dto.Post;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface PostMapper {
    List<Post> 모두조회();

    /*
    글쓰기 등록 기능
    파라미터로 받은 post 객체의 title, content 값을 posts 테이블에 저장
    id는 db에서 autoincrement로 자동 생성되기 때문에 따로 넘겨주지 않음

    <insert id="글쓰기" useGeneratedKeys="true" keyProperty="id"> 설정을 xml에ㅓ 해주면
    insert 후 자동 생성된 id 값을 post.id에 다시 채워서 사용할 수 있다.

     */

    // 게시글 작성
    void 글쓰기(Post post);

    // 게시글 수정
    void 수정하기(Post post);

    // 게시글 삭제
    void 삭제하기(Long id);

    Post 아이디조회(Long id);
}

    /*
    <mapper
        namespace="com.project.mybatis_blogwebsite.mapper.PostMapper">
    <select id="모두조회">
        SELECT id, title, content FROM posts
    </select>
    </mapper>
     */
    /*
    post 테이블 내에 있는 데이터는 0개 이상 n개까지 조회 가능
    이 메서드이름 모두조회 가 나중에 XML 파일의 <select id = "모두조회">와 이름으로 연결된다.
    xml mapper 내부에 작성한 id값과 mapper.java에서 작성한 메서드명칭을 동일하게 작성해야 한다.
    xml sql 기능의 결과와 기능결과를 service로 가져올 기능의 명칭을 서로 연결할 수 있다.
     */

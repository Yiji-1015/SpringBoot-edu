package com.example.mybatis_blogwebsite.mapper;

import com.example.mybatis_blogwebsite.dto.Post;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface PostMapper {
    List<Post> 모두조회();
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

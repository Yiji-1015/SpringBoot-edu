package com.example.mybatis_blogwebsite.mapper;

//import org.apache.catalina.User;
// 개발자가 만든 Users를 가져오는 게 아니라, 스프링 자체에서 무언가 하기 위해 만들어 놓은 위 유저를 많이 가져옴
// 진짜레알 dto에 있는 걸 가져와야 함
import com.example.mybatis_blogwebsite.dto.Users;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserMapper {
    Users 유저한명();

    List<Users> 유저전체();
}

package com.example.mybatis_blogwebsite.service;

import com.example.mybatis_blogwebsite.dto.Users;
import com.example.mybatis_blogwebsite.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserMapper userMapper;

    public List<Users> 전체유저조회기능(){
    // 나중에는 여기가 제일 코드가 긴 구간
        return userMapper.유저전체();
    }
}

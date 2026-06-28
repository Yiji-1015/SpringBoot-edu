package com.example.blog_website.service;

import com.example.blog_website.model.entity.Member;
import com.example.blog_website.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;

    // 전체회원목록 을 가져오는 기능을 사용하면 List<Member> 형탸로 멤버들의 목록을 sql에서 가져와 반환처리하겟다

    public List<Member> 전체회원목록() {
        return memberRepository.findAll();
    }

    public void 회원가입(Member member) {
        memberRepository.save(member);
    }
}

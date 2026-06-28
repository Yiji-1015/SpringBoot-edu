package com.example.blog_website.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

/*
@Controller
- 특정 경로로 접속하면 templates 하위에 존재하는 .html 화면을 웹에서 보여주기
@RestController
- @Controller + @ResponseBoy
  return 결과를 .html이 아니라 특정 데이터를 JSON으로 자동변환해서 사용
 */

@Controller
public class 흐름Controller {

    @GetMapping("/testurl")
    public String 테스트페이지(Model model){
        model.addAttribute("data_1", "안녕하세요");
        model.addAttribute("data_2", "DB에서 가져온 데이터는 이렇게 보여줄 겁니다");
        return "test";
    }
    /*
    controller를 html 화면 전용 컨트롤러와 html 화면에 관계 없이 데이터 전달, 저장, 수정, 삭제 등과 같인 역할을 진행하는 컨트롤러가 존재
    @RestController = @ResponseBody + @Controller 합쳐진 형태
    하나의 파일이름 Controller.java에는
    @Controller 또는 @RestController 둘 중 하나에만 존재해야 하며
    Controller 내에서 html 화면을 보는 것이 아닌 데이터 전달이나 저장과 같은 역할에 대한 주소가 필요할 경우 아래와 같이 @ResponseBody을 사용하여 표기할 수 있음
    @ResponseBody = html 파일이 아니라 해당 주소로 접속하면 데이터 저장/데이터 조회/수정/삭제 와 같은 역할을 위한 주소

    보통은 백/프론트 개발자가 나누어져 있을 때 데이터를 주고받는 용도와 같이 많이 사용
     */
    @ResponseBody
    @GetMapping("/api/test")
    public String 테스트페이지_2(){
        return "어떻게 보이는지 확인합시다.";
    }
}

package com.domain.SpringCommunity.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.File;

// implements WebMvcConfigurer = Spring MVC의 기본 동작을 설정 변경할 수 있게 해주는 인터페이스
@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Value("${file.upload-dir}") // application.yaml 에서 설정한 데이터를 가져오는 방법
    private String uploadDir;
    /*
    /uploads/파일명 으로 요청하면, 실제 서버 폴더에 있는 이미지 파일을 찾아서 응답
    WebMvcConfigurer 스프링부트 개발자가 만들어놓은 기능들을 WebConfig 라는 자바 클래스 파일에 가져와서 사용하겠다
    @Override = 스프링부트 개발자가 만들어놓은 기능을 우리 회사의 방식대로 재정의하여 덮어쓰기 하겠다는 표기
    회사 형식에 맞도록 덮어쓰기한 기능

    ResourceHandlerRegistry = 스프링이 이 메서드를 호출할 때 자동으로 넘겨주는 객체
    정적 자원(이미지, css, js 등) 요청 경로들을 등록하는 것
    만약 이런 URL 요청이 들어오면 아래와 같은 곳에서 데이터를 찾아서 클라이언트에게 전달해주자 와 같은 규칙을 하나씩 추가
     */

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String 절대경로 = new File(uploadDir).getAbsolutePath();
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:"+절대경로+"/");
        // 사업자 고객이 등록한 상품 이미지를 업로드하는 폴더 위치
        registry.addResourceHandler("/store/**")
                .addResourceLocations("file/사업자고객의 상품 이미지 실제 경로/");
    }
    // 실제 내 컴퓨터랑 저장되어 있는 폴더와 db에 저장되어있는 저장위치를 다르게
}

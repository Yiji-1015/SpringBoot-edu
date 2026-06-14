import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/*
@Controller
- 내 컴퓨터에 존재하는 html 파일 경로와 어디 주소로 접근해야 html 파일로 작성된 웹 코드를 보여줄 수 있을지 작성한 표기
 */

@Controller
public class IndexController {

    @GetMapping("/") // Get = 이 주소에서 html 파일을 보여줄 것이다.
    public String index(){ // 기능이름
        return"index.html"; // 메인페이지로 접근하면 index.html 에 작성한 코딩을 보여줌
    }
}
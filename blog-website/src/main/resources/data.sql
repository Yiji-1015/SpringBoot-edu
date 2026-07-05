-- Post.java에서는 테이블의 명칭을 @Table(name="posts")
-- create tabe posts로 지정하여 테이블이름을 세팅
-- Caused by: Table "POST" not found
-- entity에 지정해주는 테이블 이름과 data.sql에서 지정한 테이블이 일치하는지 확인

INSERT INTO posts(title, content ) VALUES ('첫 번째 글', '안녕하세요.첫글입니다');
INSERT INTO posts(title, content ) VALUES ( '두 번째 글', '스프링부트 공부중입니다.');
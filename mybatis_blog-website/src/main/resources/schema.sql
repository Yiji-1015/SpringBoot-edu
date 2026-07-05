DROP TABLE IF EXISTS posts;

CREATE TABLE IF NOT EXISTS posts (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    title VARCHAR(100) NOT NULL,
    content TEXT NOT NULL
    );
-- SQL은 대소문자 구분이 크게 없으므로, 스네이크 케이스로 보통 컬럼 명칭 내 구분 표기 작성

CREATE TABLE IF NOT EXISTS users (
     id INTEGER PRIMARY KEY AUTOINCREMENT,
     name VARCHAR(100) NOT NULL,
     email TEXT NOT NULL
);
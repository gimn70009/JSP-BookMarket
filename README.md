# JSP-BookMarket

JSP/Servlet 기반의 도서 쇼핑몰 및 게시판 프로젝트입니다.  
기존 BookMarket 예제 프로젝트에 회원, 도서, 게시판 기능을 추가하여 웹 애플리케이션 형태로 구현했습니다.

## 프로젝트 개요

이 프로젝트는 JSP를 이용하여 도서 목록 조회, 회원 기능, 게시판 기능을 구현한 실습용 웹 프로젝트입니다.  
MVC 구조를 일부 적용하여 Controller, DAO, DTO, JSP 화면을 분리하였습니다.

## 개발 환경

- Java
- JSP / Servlet
- JDBC
- MySQL
- Apache Tomcat
- Eclipse
- Bootstrap

## 주요 기능

### 도서 관련 기능

- 도서 목록 조회
- 도서 상세 조회
- 도서 등록
- 도서 수정
- 도서 삭제
- 도서 이미지 업로드

### 회원 관련 기능

- 회원가입
- 로그인
- 로그아웃
- 회원 정보 조회
- 회원 정보 수정
- 회원 탈퇴

### 게시판 기능

- 게시글 목록 조회
- 게시글 상세 조회
- 게시글 작성
- 게시글 수정
- 게시글 삭제
- 댓글/답글 작성
- 조회수 증가
- 작성자 권한 확인

### 관리자 기능

- 관리자 로그인
- 회원 관리
- 게시글 관리
- 도서 관리

## 프로젝트 구조

```text
JSP-BookMarket
├── src
│   └── main
│       ├── java
│       │   ├── dao
│       │   ├── dto
│       │   ├── filter
│       │   └── mvc
│       │       ├── controller
│       │       ├── database
│       │       └── model
│       └── webapp
│           ├── resources
│           │   ├── css
│           │   └── images
│           ├── board
│           ├── member
│           └── *.jsp
├── .classpath
├── .project
└── .gitignore
```

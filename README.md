# 📚 JSP-BookMarket

JSP/Servlet 기반의 **도서 쇼핑몰 및 게시판 웹 프로젝트**입니다.  

---

## 📌 프로젝트 소개

이 프로젝트는 JSP와 Servlet을 활용하여 만든 도서 쇼핑몰 프로젝트입니다.  
도서 목록 조회, 회원 관리, 장바구니, 게시판, 댓글/답글, 관리자 기능을 포함하고 있습니다.

일부 기능은 MVC 구조를 적용하여  
**Controller, DAO, DTO, JSP 화면**을 분리하여 구현했습니다.

---

## 🛠 개발 환경

| 구분 | 사용 기술 |
|---|---|
| Language | Java |
| Web | JSP, Servlet |
| Database | MySQL |
| DB Access | JDBC |
| Server | Apache Tomcat |
| IDE | Eclipse |
| Frontend | HTML, CSS, JavaScript, Bootstrap |

---

## ✨ 주요 기능

### 📖 도서 기능

- 도서 목록 조회
- 도서 상세 조회
- 도서 등록
- 도서 수정
- 도서 삭제
- 도서 이미지 업로드

### 👤 회원 기능

- 회원가입
- 로그인
- 로그아웃
- 회원 정보 조회
- 회원 정보 수정
- 회원 탈퇴

### 🛒 장바구니 기능

- 도서 장바구니 추가
- 장바구니 목록 조회
- 장바구니 항목 삭제
- 주문 처리
- 주문 취소

### 📝 게시판 기능

- 게시글 목록 조회
- 게시글 상세 조회
- 게시글 작성
- 게시글 수정
- 게시글 삭제
- 댓글/답글 작성
- 조회수 증가
- 작성자 권한 확인

### 🔐 관리자 기능

- 관리자 로그인
- 회원 관리
- 도서 관리
- 게시글 관리

---

## 📁 프로젝트 구조

```text
JSP-BookMarket
├── .settings
├── src
│   └── main
│       ├── java
│       │   ├── bundle
│       │   ├── dao
│       │   ├── dto
│       │   ├── filter
│       │   └── mvc
│       │       ├── controller
│       │       ├── database
│       │       └── model
│       └── webapp
│           ├── META-INF
│           ├── WEB-INF
│           ├── board
│           ├── member
│           ├── resources
│           │   ├── css
│           │   ├── images
│           │   ├── js
│           │   └── sql
│           ├── addBook.jsp
│           ├── addCart.jsp
│           ├── book.jsp
│           ├── books.jsp
│           ├── cart.jsp
│           └── ...
├── .classpath
├── .project
└── .gitignore

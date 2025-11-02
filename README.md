# JWT Authentication Demo

Spring Boot와 Kotlin을 사용한 JWT 인증 데모 애플리케이션입니다.

## 기술 스택

- **Framework**: Spring Boot 3.2.1
- **Language**: Kotlin 2.1.21
- **Database**: MariaDB
- **Security**: Spring Security + JWT
- **Build Tool**: Gradle (Kotlin DSL)

## 주요 기능

- 사용자 회원가입 및 로그인
- JWT 토큰 기반 인증
- Spring Security를 통한 보안 설정
- MariaDB 데이터베이스 연동
- Swagger/OpenAPI 문서화

## 의존성

- Spring Boot Starter Web
- Spring Boot Starter Data JPA
- Spring Boot Starter Security
- Spring Boot Starter Validation
- Spring Boot DevTools
- MariaDB JDBC Driver
- JJWT (JSON Web Token)
- SpringDoc OpenAPI

## 실행 방법

### 1. 데이터베이스 설정

`src/main/resources/application.yml` 파일에서 데이터베이스 연결 정보를 확인하세요.

### 2. 애플리케이션 실행

```bash
./gradlew bootRun
```

### 3. API 문서 확인

애플리케이션 실행 후 다음 URL에서 API 문서를 확인할 수 있습니다:
- Swagger UI: http://localhost:8080/swagger-ui.html

## 프로젝트 구조

```
src/main/kotlin/com/codelab/jwtAuthDemo/
├── config/          # 설정 클래스들
├── controller/      # REST 컨트롤러들
├── dto/            # 데이터 전송 객체들
├── entity/         # JPA 엔티티들
├── repository/     # 데이터 접근 계층
├── service/        # 비즈니스 로직 계층
└── util/           # 유틸리티 클래스들
```

## API 엔드포인트

- `POST /api/auth/register` - 사용자 회원가입
- `POST /api/auth/login` - 사용자 로그인
- `GET /api/user/profile` - 사용자 프로필 조회 (인증 필요)

## 개발 환경

- Java 17+
- Gradle 8.14
- Spring Boot 3.2.1
- Kotlin 2.1.21

## 라이선스

이 프로젝트는 MIT 라이선스 하에 배포됩니다.

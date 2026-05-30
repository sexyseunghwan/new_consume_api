# 🚀 애플리케이션 실행 가이드

## 📝 실행 스크립트

현재 프로젝트에는 3개의 실행 스크립트가 준비되어 있습니다.

### 1️⃣ `run.sh` - 기본 실행
가장 간단한 실행 방법입니다.

```bash
./run.sh
```

**특징:**
- 빌드 후 즉시 실행
- 기본 프로파일 사용
- 최소한의 출력

---

### 2️⃣ `build-and-run-local.sh` - Local 프로파일
로컬 개발 환경에서 실행합니다.

```bash
./build-and-run-local.sh
```

**특징:**
- Spring Profile: `local`
- 포트 충돌 체크 (8080)
- 기존 프로세스 종료 옵션
- 색상이 있는 출력

---

### 3️⃣ `build-and-run-dev.sh` - Dev 프로파일
개발 환경에서 실행합니다.

```bash
./build-and-run-dev.sh
```

**특징:**
- Spring Profile: `dev`
- 포트 충돌 체크 (8080)
- 기존 프로세스 종료 옵션
- 색상이 있는 출력

---

## 🧪 테스트 API 엔드포인트

애플리케이션이 실행되면 다음 API들을 Postman에서 테스트할 수 있습니다.

### 1. 상태 확인 (GET)
서버가 정상 동작하는지 확인합니다.

```
GET http://localhost:8080/api/v1/login/status
```

**응답 예시:**
```json
{
  "status": "SUCCESS",
  "message": "API 서버가 정상적으로 동작중입니다.",
  "timestamp": 1705234567890
}
```

---

### 2. 테스트 사용자 목록 조회 (GET)
로그인 테스트에 사용할 수 있는 계정 목록을 조회합니다.

```
GET http://localhost:8080/api/v1/login/test-users
```

**응답 예시:**
```json
{
  "status": "SUCCESS",
  "message": "테스트 사용자 목록",
  "users": [
    ["testuser", "password123", "일반 사용자"],
    ["admin", "admin123", "관리자"],
    ["user1", "user1234", "테스트 사용자"]
  ],
  "info": "위의 username과 password로 로그인 테스트가 가능합니다."
}
```

---

### 3. 로그인 (POST)
실제 로그인을 수행합니다.

```
POST http://localhost:8080/api/v1/login
Content-Type: application/json
```

**요청 Body:**
```json
{
  "username": "testuser",
  "password": "password123"
}
```

**성공 응답:**
```json
{
  "status": "SUCCESS",
  "message": "로그인 성공",
  "token": "mock_token_testuser_a1b2c3d4",
  "userInfo": {
    "username": "testuser",
    "email": "test@example.com",
    "name": "홍길동"
  }
}
```

**실패 응답 (잘못된 아이디):**
```json
{
  "status": "ID_ERR",
  "message": "존재하지 않는 아이디입니다.",
  "token": null,
  "userInfo": null
}
```

**실패 응답 (잘못된 비밀번호):**
```json
{
  "status": "PW_ERR",
  "message": "비밀번호가 일치하지 않습니다.",
  "token": null,
  "userInfo": null
}
```

---

## 🔧 테스트 계정 정보

| Username | Password | 설명 |
|----------|----------|------|
| testuser | password123 | 일반 사용자 |
| admin | admin123 | 관리자 |
| user1 | user1234 | 테스트 사용자 |

---

## 📌 참고사항

- **포트:** 기본적으로 8080 포트를 사용합니다
- **데이터베이스:** Mock 데이터를 사용하므로 DB 연결이 필요없습니다
- **프로파일 설정:** `src/main/resources/application.yml` 파일에서 설정 가능

---

## 🛑 애플리케이션 종료

터미널에서 `Ctrl + C` 를 눌러 종료할 수 있습니다.

특정 포트를 사용하는 프로세스를 강제 종료하려면:

```bash
# 8080 포트를 사용하는 프로세스 확인
lsof -ti:8080

# 해당 프로세스 종료
kill -9 $(lsof -ti:8080)
```

# 📝 로깅(Logging) 가이드

## 📂 로그 파일 위치

모든 로그 파일은 프로젝트 루트의 `logs/` 디렉토리에 생성됩니다.

```
logs/
├── api_info.log         # INFO 레벨 이상의 모든 로그
├── api_error.log        # ERROR 레벨 로그만
├── api_auth.log         # 인증 관련 로그
└── api_json_info.log    # JSON API 관련 로그
```

## 🔧 로그 설정 파일

### Log4j2 설정
- **Local**: `src/main/resources/log4j2/log4j2-local.xml`
- **Dev**: `src/main/resources/log4j2/log4j2-dev.xml`

### 로그 레벨 설정
현재 설정:
- **Root Logger**: ERROR
- **Spring Framework**: INFO
- **Project (com.consume_api.api)**: DEBUG

## 📊 로그 형식

### Console 출력 (색상 포함)
```
2026-01-14 23:07:52 INFO [http-nio-8080-exec-1] com.consume_api.api.controller.LoginController: 로그인 요청: username=testuser
```

### 파일 출력
```
2026-01-14 23:07:52 INFO c.c.a.c.LoginController [http-nio-8080-exec-1] 로그인 요청: username=testuser
```

## 💡 사용 예시

### Controller에서 로깅
```java
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
public class LoginController {

    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        log.info("로그인 요청: username={}", request.getUsername());
        log.debug("상세 정보: {}", request);
        // ...
    }
}
```

### Service에서 로깅
```java
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class LoginServiceImpl implements LoginService {

    public LoginResponse login(LoginRequest request) {
        log.info("로그인 시도: username={}", request.getUsername());

        if (user == null) {
            log.warn("존재하지 않는 사용자: {}", request.getUsername());
            return errorResponse;
        }

        log.info("로그인 성공: username={}, token={}", username, token);
        return successResponse;
    }
}
```

### Error 로깅
```java
try {
    // 작업 수행
} catch (Exception e) {
    log.error("작업 실패: {}", e.getMessage(), e);
    throw e;
}
```

## 🎯 로그 레벨별 용도

| 레벨 | 용도 | 예시 |
|------|------|------|
| **ERROR** | 심각한 오류 | DB 연결 실패, 예외 발생 |
| **WARN** | 경고 메시지 | 잘못된 로그인 시도, deprecated 사용 |
| **INFO** | 일반 정보 | 요청 처리, 트랜잭션 완료 |
| **DEBUG** | 디버깅 정보 | 변수 값, 흐름 추적 |
| **TRACE** | 매우 상세한 정보 | 프레임워크 내부 동작 |

## 🔍 로그 확인 방법

### 실시간 로그 확인
```bash
# Info 로그 실시간 모니터링
tail -f logs/api_info.log

# Error 로그 실시간 모니터링
tail -f logs/api_error.log
```

### 특정 키워드 검색
```bash
# "로그인" 키워드 검색
grep "로그인" logs/api_info.log

# ERROR 레벨만 검색
grep "ERROR" logs/api_info.log

# 특정 날짜 검색
grep "2026-01-14" logs/api_info.log
```

### 최근 로그만 보기
```bash
# 최근 50줄
tail -50 logs/api_info.log

# 최근 100줄
tail -100 logs/api_info.log
```

## 🎨 로그 패턴 커스터마이징

`log4j2-local.xml` 또는 `log4j2-dev.xml`에서 패턴을 변경할 수 있습니다:

```xml
<Property name="layoutPattern">
    %d{yyyy-MM-dd HH:mm:ss} %-5level [%t] %C: %msg%n%throwable
</Property>
```

### 패턴 요소 설명
- `%d{pattern}`: 날짜/시간
- `%-5level`: 로그 레벨 (왼쪽 정렬, 5자리)
- `%t`: 스레드 이름
- `%C`: 전체 클래스 이름
- `%msg`: 로그 메시지
- `%n`: 줄바꿈
- `%throwable`: 예외 스택 트레이스

## 📊 프로파일별 로그 설정

### Local 프로파일
- 콘솔 + 파일 출력
- DEBUG 레벨
- 색상 출력 활성화

### Dev 프로파일
- 콘솔 + 파일 출력
- INFO 레벨
- 상세 로깅

## 🧹 로그 파일 관리

### 로그 파일 삭제
```bash
# 모든 로그 파일 삭제
rm -f logs/*.log

# 특정 로그만 삭제
rm -f logs/api_error.log
```

### 로그 파일 압축 (보관용)
```bash
# 날짜별 압축
tar -czf logs_backup_$(date +%Y%m%d).tar.gz logs/
```

## 📌 주의사항

1. **민감한 정보 로깅 금지**
   - 비밀번호, 토큰, 개인정보 등을 로그에 남기지 마세요
   - 필요시 마스킹 처리: `log.info("User: {}, Password: ****", username)`

2. **과도한 로깅 주의**
   - 운영 환경에서는 DEBUG 레벨 사용 자제
   - 루프 안에서의 로깅 최소화

3. **로그 파일 크기 관리**
   - 필요시 RollingFileAppender 사용
   - 오래된 로그는 정기적으로 삭제 또는 압축

## 🚀 빠른 시작

애플리케이션을 실행하면 자동으로 로그가 생성됩니다:

```bash
./run.sh
# 또는
./build-and-run-local.sh
```

로그 확인:
```bash
tail -f logs/api_info.log
```

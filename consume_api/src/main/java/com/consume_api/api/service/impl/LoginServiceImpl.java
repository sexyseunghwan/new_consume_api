package com.consume_api.api.service.impl;

import com.consume_api.api.dto.LoginRequest;
import com.consume_api.api.dto.LoginResponse;
import com.consume_api.api.enums.PublicStatus;
import com.consume_api.api.service.LoginService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
@Slf4j
public class LoginServiceImpl implements LoginService {

    // Mock 사용자 데이터 (실제로는 DB에서 조회)
    private static final Map<String, MockUser> MOCK_USERS = new HashMap<>();

    static {
        // 테스트용 사용자 데이터
        MOCK_USERS.put("testuser", new MockUser("testuser", "password123", "test@example.com", "홍길동"));
        MOCK_USERS.put("admin", new MockUser("admin", "admin123", "admin@example.com", "관리자"));
        MOCK_USERS.put("user1", new MockUser("user1", "user1234", "user1@example.com", "김철수"));
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        log.info("로그인 시도: username={}", request.getUsername());

        // 입력값 검증
        if (request.getUsername() == null || request.getUsername().isEmpty()) {
            return LoginResponse.builder()
                    .status(PublicStatus.ID_ERR)
                    .message("아이디를 입력해주세요.")
                    .build();
        }

        if (request.getPassword() == null || request.getPassword().isEmpty()) {
            return LoginResponse.builder()
                    .status(PublicStatus.PW_ERR)
                    .message("비밀번호를 입력해주세요.")
                    .build();
        }

        // 사용자 조회
        MockUser user = MOCK_USERS.get(request.getUsername());
        if (user == null) {
            log.warn("존재하지 않는 사용자: {}", request.getUsername());
            return LoginResponse.builder()
                    .status(PublicStatus.ID_ERR)
                    .message("존재하지 않는 아이디입니다.")
                    .build();
        }

        // 비밀번호 확인
        if (!user.getPassword().equals(request.getPassword())) {
            log.warn("비밀번호 불일치: {}", request.getUsername());
            return LoginResponse.builder()
                    .status(PublicStatus.PW_ERR)
                    .message("비밀번호가 일치하지 않습니다.")
                    .build();
        }

        // 로그인 성공 - 토큰 생성 (Mock)
        String token = generateMockToken(user.getUsername());
        log.info("로그인 성공: username={}, token={}", request.getUsername(), token);

        return LoginResponse.builder()
                .status(PublicStatus.SUCCESS)
                .message("로그인 성공")
                .token(token)
                .userInfo(LoginResponse.UserInfo.builder()
                        .username(user.getUsername())
                        .email(user.getEmail())
                        .name(user.getName())
                        .build())
                .build();
    }

    private String generateMockToken(String username) {
        // 실제로는 JWT 토큰 생성
        return "mock_token_" + username + "_" + UUID.randomUUID().toString().substring(0, 8);
    }

    // Mock 사용자 클래스
    private static class MockUser {
        private final String username;
        private final String password;
        private final String email;
        private final String name;

        public MockUser(String username, String password, String email, String name) {
            this.username = username;
            this.password = password;
            this.email = email;
            this.name = name;
        }

        public String getUsername() {
            return username;
        }

        public String getPassword() {
            return password;
        }

        public String getEmail() {
            return email;
        }

        public String getName() {
            return name;
        }
    }
}

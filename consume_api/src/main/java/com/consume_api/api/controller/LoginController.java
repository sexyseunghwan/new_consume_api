package com.consume_api.api.controller;

import com.consume_api.api.dto.LoginRequest;
import com.consume_api.api.dto.LoginResponse;
import com.consume_api.api.enums.PublicStatus;
import com.consume_api.api.service.LoginService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/login")
@Slf4j
@RequiredArgsConstructor
public class LoginController {

    private final LoginService loginService;

    /**
     * 로그인 API
     * POST /api/v1/login
     */
    @PostMapping
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        log.info("로그인 요청: username={}", request.getUsername());
        LoginResponse response = loginService.login(request);
        return ResponseEntity.ok(response);
    }

    /**
     * 로그인 상태 체크 API (테스트용)
     * GET /api/v1/login/status
     */
    @GetMapping("/status")
    public ResponseEntity<Map<String, Object>> checkStatus() {
        log.info("로그인 상태 체크 요청");
        Map<String, Object> response = new HashMap<>();
        response.put("status", PublicStatus.SUCCESS);
        response.put("message", "API 서버가 정상적으로 동작중입니다.");
        response.put("timestamp", System.currentTimeMillis());
        return ResponseEntity.ok(response);
    }

    /**
     * 테스트 사용자 목록 조회 API (개발용)
     * GET /api/v1/login/test-users
     */
    @GetMapping("/test-users")
    public ResponseEntity<Map<String, Object>> getTestUsers() {
        log.info("테스트 사용자 목록 조회");
        Map<String, Object> response = new HashMap<>();
        response.put("status", PublicStatus.SUCCESS);
        response.put("message", "테스트 사용자 목록");
        response.put("users", new String[][]{
                {"testuser", "password123", "일반 사용자"},
                {"admin", "admin123", "관리자"},
                {"user1", "user1234", "테스트 사용자"}
        });
        response.put("info", "위의 username과 password로 로그인 테스트가 가능합니다.");
        return ResponseEntity.ok(response);
    }
}

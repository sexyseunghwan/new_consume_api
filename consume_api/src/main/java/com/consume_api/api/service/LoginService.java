package com.consume_api.api.service;

import com.consume_api.api.dto.LoginRequest;
import com.consume_api.api.dto.LoginResponse;

public interface LoginService {
    LoginResponse login(LoginRequest request);
}

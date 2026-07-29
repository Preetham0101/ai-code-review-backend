package com.preetham.aicodereview.service;

import com.preetham.aicodereview.dto.LoginRequest;
import com.preetham.aicodereview.dto.LoginResponse;
import com.preetham.aicodereview.dto.RegisterRequest;

public interface AuthService {

    String register(RegisterRequest request);

    LoginResponse login(LoginRequest request);
}
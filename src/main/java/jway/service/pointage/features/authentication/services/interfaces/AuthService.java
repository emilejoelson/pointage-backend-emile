package jway.service.pointage.features.authentication.services.interfaces;

import jway.service.pointage.features.authentication.dto.request.LoginRequest;
import jway.service.pointage.features.authentication.dto.response.LoginResponse;

public interface AuthService {
    LoginResponse login(LoginRequest request);
}

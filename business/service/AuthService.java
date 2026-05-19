package m3.module3.business.service;

import m3.module3.dto.request.LoginRequest;
import m3.module3.dto.response.LoginResponse;
import m3.module3.dto.response.UserProfileResponse;

public interface AuthService {

    LoginResponse login(LoginRequest request);
    UserProfileResponse getCurrentUserProfile(String email);
    LoginResponse refreshToken(String refreshToken);

}

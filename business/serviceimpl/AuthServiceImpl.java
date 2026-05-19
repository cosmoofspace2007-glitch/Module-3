package m3.module3.business.serviceimpl;

import lombok.RequiredArgsConstructor;
import m3.module3.business.service.AuthService;
import m3.module3.config.JwtTokenProvider;
import m3.module3.dto.request.LoginRequest;
import m3.module3.dto.response.LoginResponse;
import m3.module3.dto.response.UserProfileResponse;
import m3.module3.entity.Users;
import m3.module3.repository.UserRepository;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;


    @Override
    public LoginResponse login(LoginRequest request) {

        Users user = userRepository
                .findByUsername(request.getUsername())
                .orElseThrow(() -> new BadCredentialsException("Invalid username"));

        boolean matches = passwordEncoder.matches(request.getPassword(), user.getPasswordHash());

        if (!matches)
        {
            throw new BadCredentialsException("Invalid password");
        }

        String token = jwtTokenProvider.generateToken(user.getUsername(), user.getRole().name());

        return new LoginResponse(token);
    }


    @Override
    public UserProfileResponse getCurrentUserProfile(String username) {

        Users user = userRepository
                .findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return new UserProfileResponse(
                user.getUserId(),
                user.getFullName(),
                user.getEmail(),
                user.getRole().name()
        );
    }

    @Override
    public LoginResponse refreshToken(String refreshToken) {
        if (jwtTokenProvider.validateToken(refreshToken))
        {
            String username = jwtTokenProvider.getEmailFromJWT(refreshToken);
            Users user = userRepository.findByUsername(username)
                    .orElseThrow(() -> new BadCredentialsException("User not found"));

            String newAccessToken = jwtTokenProvider.generateToken(user.getUsername(), user.getRole().name());

            return new LoginResponse(newAccessToken);
        }
        throw new BadCredentialsException("Refresh token không hợp lệ hoặc đã hết hạn!");
    }

}
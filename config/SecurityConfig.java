package m3.module3.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Autowired
    @Lazy
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    public void setJwtAuthenticationFilter(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public PasswordEncoder passwordEncoder()
    {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http.csrf(csrf -> csrf.disable())
             .authorizeHttpRequests(auth -> auth

                             .requestMatchers("/api/auth/login").permitAll()

                             .requestMatchers(HttpMethod.GET, "/api/auth/me")
                             .hasAnyAuthority("ADMIN", "MENTOR", "STUDENT")

                             .requestMatchers(HttpMethod.GET, "/api/users/**")
                             .hasRole("ADMIN")

                             .requestMatchers(HttpMethod.POST, "/api/users")
                             .hasRole("ADMIN")

                             .requestMatchers(HttpMethod.PUT, "/api/users/**")
                             .hasRole("ADMIN")

                             .requestMatchers(HttpMethod.DELETE, "/api/users/**")
                             .hasRole("ADMIN")


                             .requestMatchers(HttpMethod.GET, "/api/students")
                             .hasAnyRole("ADMIN", "MENTOR")

                             .requestMatchers(HttpMethod.GET, "/api/students/**")
                             .hasAnyRole("ADMIN", "MENTOR", "STUDENT")

                             .requestMatchers(HttpMethod.POST, "/api/students")
                             .hasRole("ADMIN")

                             .requestMatchers(HttpMethod.PUT, "/api/students/**")
                             .hasAnyRole("ADMIN", "STUDENT")

                             .requestMatchers(HttpMethod.GET, "/api/mentors")
                             .hasAnyRole("ADMIN", "STUDENT")

                             .requestMatchers(HttpMethod.GET, "/api/mentors/**")
                             .hasAnyRole("ADMIN", "MENTOR", "STUDENT")

                             .requestMatchers(HttpMethod.POST, "/api/mentors")
                             .hasRole("ADMIN")

                             .requestMatchers(HttpMethod.PUT, "/api/mentors/**")
                             .hasAnyRole("ADMIN", "MENTOR")

                             .requestMatchers(HttpMethod.GET, "/api/internship_phases/**")
                             .hasAnyRole("ADMIN", "MENTOR", "STUDENT")

                             .requestMatchers(HttpMethod.POST, "/api/internship_phases")
                             .hasRole("ADMIN")

                             .requestMatchers(HttpMethod.PUT, "/api/internship_phases/**")
                             .hasRole("ADMIN")

                             .requestMatchers(HttpMethod.DELETE, "/api/internship_phases/**")
                             .hasRole("ADMIN")

                             .requestMatchers(HttpMethod.GET, "/api/evaluation_criteria/**")
                             .hasAnyRole("ADMIN", "MENTOR", "STUDENT")

                             .requestMatchers(HttpMethod.POST, "/api/evaluation_criteria")
                             .hasRole("ADMIN")

                             .requestMatchers(HttpMethod.PUT, "/api/evaluation_criteria/**")
                             .hasRole("ADMIN")

                             .requestMatchers(HttpMethod.DELETE, "/api/evaluation_criteria/**")
                             .hasRole("ADMIN")

                             .requestMatchers(HttpMethod.GET, "/api/assessment_rounds/**")
                             .hasAnyRole("ADMIN", "MENTOR", "STUDENT")

                             .requestMatchers(HttpMethod.POST, "/api/assessment_rounds")
                             .hasRole("ADMIN")

                             .requestMatchers(HttpMethod.PUT, "/api/assessment_rounds/**")
                             .hasRole("ADMIN")

                             .requestMatchers(HttpMethod.DELETE, "/api/assessment_rounds/**")
                             .hasRole("ADMIN")

                             .requestMatchers(HttpMethod.GET, "/api/round_criteria/**")
                             .hasAnyRole("ADMIN", "MENTOR", "STUDENT")

                             .requestMatchers(HttpMethod.POST, "/api/round_criteria")
                             .hasRole("ADMIN")

                             .requestMatchers(HttpMethod.PUT, "/api/round_criteria/**")
                             .hasRole("ADMIN")

                             .requestMatchers(HttpMethod.DELETE, "/api/round_criteria/**")
                             .hasRole("ADMIN")

                             .requestMatchers(HttpMethod.GET, "/api/internship_assignments/**")
                             .hasAnyRole("ADMIN", "MENTOR", "STUDENT")

                             .requestMatchers(HttpMethod.POST, "/api/internship_assignments")
                             .hasRole("ADMIN")

                             .requestMatchers(HttpMethod.PUT, "/api/internship_assignments/*/status")
                             .hasRole("ADMIN")

                             .requestMatchers(HttpMethod.GET, "/api/assessment_results/**")
                             .hasAnyRole("ADMIN", "MENTOR", "STUDENT")

                             .requestMatchers(HttpMethod.POST, "/api/assessment_results")
                             .hasRole("MENTOR")

                             .requestMatchers(HttpMethod.PUT, "/api/assessment_results/**")
                             .hasRole("MENTOR")


                             .anyRequest()
                             .authenticated()
             );
        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
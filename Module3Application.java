package m3.module3;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class Module3Application {

    public static void main(String[] args) {
        SpringApplication.run(Module3Application.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(PasswordEncoder passwordEncoder)
    {
        return args -> {
            System.out.println(passwordEncoder.encode("b@1234"));
            System.out.println(passwordEncoder.encode("nvd58@"));
            System.out.println(passwordEncoder.encode("tmd445566#@"));
        };
    }

}

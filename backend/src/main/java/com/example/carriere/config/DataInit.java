package com.example.carriere.config;

import com.example.carriere.model.User;
import com.example.carriere.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInit {

  @Bean
  CommandLineRunner init(UserRepository repo, PasswordEncoder encoder) {
    return args -> { //equivalent a public void run(String... args) {

      if (repo.findByUsername("admin").isEmpty()) { //Vérifier si l'utilisateur existe

        User user = new User();//object
        user.setUsername("admin");
        user.setEmail("admin@test.com");
        user.setPassword(encoder.encode("1234"));
        user.setRole("ROLE_ADMIN");//Spring Security,les rôles commencent par ROLE_
        user.setEnabled(true);// cpmote est actif

        repo.save(user);
      }

    };
  }
}

package com.salle.salle;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.salle.salle.model.User_Salle;
import com.salle.salle.repository.UserSalleRepository;

@SpringBootApplication
public class SalleApplication  implements CommandLineRunner{

private final UserSalleRepository userSalleRepository;
private final PasswordEncoder passwordEncoder;

  public SalleApplication (UserSalleRepository userSalleRepository ,PasswordEncoder passwordEncoder) {
        this.userSalleRepository = userSalleRepository;
           this.passwordEncoder = passwordEncoder;
    }
	public static void main(String[] args) {
		SpringApplication.run(SalleApplication.class, args);
	}
    @Override
    public void run(String... args) {
    if (!userSalleRepository.existsByUsername("admin")) {
           User_Salle admin = new User_Salle();
  admin.setName("Admin");
  admin.setUsername("admin");
  admin.setPassword(passwordEncoder.encode("admin")); // encodage ici
  admin.setEmail("admin@gmail.com");
  admin.setRole(User_Salle.Role.ADMIN);
  userSalleRepository.save(admin);
        }
}
}
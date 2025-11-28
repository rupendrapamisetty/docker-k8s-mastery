package com.example.demo;

import jakarta.persistence.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import java.util.List;

@SpringBootApplication
// 2. The Controller (API Endpoint)
@RestController
@CrossOrigin(origins = "*") // <--- ADD THIS LINE! (Allows everyone to access)
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    // 1. The Repository (Data Access)
    private final UserRepository userRepository;
    public DemoApplication(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // 2. The Controller (API Endpoint)
    @GetMapping("/users")
    public List<User> getUsers() {
        return userRepository.findAll();
    }
}

// 3. The Entity (Database Table Mapping)
@Entity
@Table(name = "users")
class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    public String name;
    public String role;
}

// 4. The Interface (SQL Magic)
interface UserRepository extends JpaRepository<User, Long> {}
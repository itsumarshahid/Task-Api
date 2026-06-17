package task_manager_api.Task.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import task_manager_api.Task.DTO.AuthResponse;
import task_manager_api.Task.DTO.LoginRequest;
import task_manager_api.Task.DTO.RegisterRequest;
import task_manager_api.Task.Entity.User;
import task_manager_api.Task.Security.JwtUtil;
import task_manager_api.Task.Service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {
@Autowired
    private  UserService userService;
@Autowired
private PasswordEncoder passwordEncoder;
@Autowired
private JwtUtil jwtUtil;



    @PostMapping("/register")
    public ResponseEntity<String> registerUser(
            @Valid @RequestBody RegisterRequest request
    ) {

        User existingUser = userService.findByUsername(request.getUsername().trim());

        if (existingUser != null) {
            return ResponseEntity
                    .badRequest()
                    .body("Username already exists");
        }

        User user = new User();

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());

        user.setPassword(request.getPassword());

        userService.saveNewUser(user);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("User registered successfully");
    }

    // LOGIN USER
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(
            @RequestBody LoginRequest request
    ) {

        User user = userService.findByUsername(request.getUsername().trim());

        if (user == null) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid username or password");
        }



         if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid username or password");
        }



        String token = jwtUtil.generateToken(user.getUsername());

        return ResponseEntity.ok(new AuthResponse(token));
    }
}
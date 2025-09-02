    package com.example.ludo.controller;

    import java.util.Map;
    import java.util.Optional;

    import org.springframework.http.HttpStatus;
    import org.springframework.http.ResponseEntity;
    import org.springframework.security.authentication.AuthenticationManager;
    import org.springframework.security.authentication.BadCredentialsException;
    import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
    import org.springframework.security.crypto.password.PasswordEncoder;
    import org.springframework.web.bind.annotation.*;

    import com.example.ludo.entity.User;
    import com.example.ludo.repository.UserRepository;
    import com.example.ludo.security.JwtUtil;

    @RestController
    @RequestMapping("/api/auth")
    public class AuthController {

        private final AuthenticationManager authenticationManager;
        private final JwtUtil jwtUtil;
        private final UserRepository userRepository;
        private final PasswordEncoder passwordEncoder;

        public AuthController(AuthenticationManager authenticationManager, JwtUtil jwtUtil,
                            UserRepository userRepository, PasswordEncoder passwordEncoder) {
            this.authenticationManager = authenticationManager;
            this.jwtUtil = jwtUtil;
            this.userRepository = userRepository;
            this.passwordEncoder = passwordEncoder;
        }

        @PostMapping("/login")
        public ResponseEntity<?> login(@RequestBody User userRequest) {
            Optional<User> userOpt = userRepository.findByUsername(userRequest.getUsername());
            if(userOpt.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Utilisateur non trouvé"));
            }

            try {
                authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(userRequest.getUsername(), userRequest.getPassword())
                );
                String token = jwtUtil.generateToken(userRequest.getUsername());
                return ResponseEntity.ok(new JwtResponse(token));

            } catch (BadCredentialsException e) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Mot de passe incorrect"));
            }
        }

        @PostMapping("/register")
        public String register(@RequestBody User userRequest) {
            // Vérifier si l'utilisateur existe déjà
            if(userRepository.findByUsername(userRequest.getUsername()).isPresent()) {
                return "Username "+userRequest.getUsername()+" already exists";
            }

            // Encoder le mot de passe
            String encodedPassword = passwordEncoder.encode(userRequest.getPassword());

            // Créer l'utilisateur et sauvegarder
            User user = new User();
            user.setUsername(userRequest.getUsername());
            user.setPassword(encodedPassword);
            userRepository.save(user);

            return "User registered successfully";
        }

    }

class JwtResponse {
    private String type;
    private String token;

    public JwtResponse(String token) {
        this.type = "Bearer";
        this.token = token;
    }

    // getters
    public String getType() { return type; }
    public String getToken() { return token; }
}
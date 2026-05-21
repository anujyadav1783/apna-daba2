package com.example.sports.controller;
import com.example.sports.config.JwtTokenProvider; import com.example.sports.dto.AuthRequest; import com.example.sports.model.*; import com.example.sports.repository.UserRepository;
import org.springframework.http.ResponseEntity; import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/auth") public class AuthController {
 private final UserRepository userRepository; private final JwtTokenProvider tokenProvider; private final BCryptPasswordEncoder encoder=new BCryptPasswordEncoder();
 public AuthController(UserRepository u,JwtTokenProvider t){this.userRepository=u;this.tokenProvider=t;}
 @PostMapping("/register") public ResponseEntity<?> register(@RequestBody AuthRequest req){ if(userRepository.findByUsername(req.getUsername()).isPresent()) return ResponseEntity.badRequest().body("user exists"); User u=new User(); u.setUsername(req.getUsername()); u.setPassword(encoder.encode(req.getPassword())); u.setRole(Role.ROLE_PLAYER); userRepository.save(u); return ResponseEntity.ok("registered"); }
 @PostMapping("/login") public ResponseEntity<?> login(@RequestBody AuthRequest req){ return userRepository.findByUsername(req.getUsername()).map(u->{ if(encoder.matches(req.getPassword(),u.getPassword())){String token=tokenProvider.generateToken(u.getUsername(),u.getRole().name()); return ResponseEntity.ok(token);} else return ResponseEntity.status(401).body("bad creds"); }).orElse(ResponseEntity.status(404).body("user not found")); }
}

package com.dukaansaathi.controller;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.web.bind.annotation.*;
import com.dukaansaathi.model.User;
import com.dukaansaathi.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;
    private final SecurityContextRepository securityContextRepository;
    public AuthController(UserService userService, SecurityContextRepository repo) {
        this.userService = userService; this.securityContextRepository = repo;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        try {
            User saved = userService.registerUser(user);
            Map<String,Object> body = new LinkedHashMap<>();
            body.put("message", "Account created successfully!"); body.put("userId", saved.getId());
            body.put("ownerName", saved.getOwnerName()); body.put("shopName", saved.getShopName()); body.put("email", saved.getEmail());
            return ResponseEntity.status(HttpStatus.CREATED).body(body);
        } catch (IllegalArgumentException ex) { return ResponseEntity.badRequest().body(Map.of("message", ex.getMessage())); }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String,String> credentials,
            HttpServletRequest request, HttpServletResponse response) {
        try {
            User user = userService.loginUser(credentials.get("email"), credentials.get("password"));
            Authentication authentication = new UsernamePasswordAuthenticationToken(
                    user.getEmail(), null, Collections.emptyList());
            SecurityContext context = SecurityContextHolder.createEmptyContext();
            context.setAuthentication(authentication);
            SecurityContextHolder.setContext(context);
            // Create the session before saving the context. This ensures that the
            // response contains a JSESSIONID which Postman can send on later calls.
            HttpSession session = request.getSession(true);
            session.setAttribute(HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY, context);
            securityContextRepository.saveContext(context, request, response);
            Map<String,Object> body = new LinkedHashMap<>();
            body.put("message", "Login successful!"); body.put("userId", user.getId());
            body.put("ownerName", user.getOwnerName()); body.put("shopName", user.getShopName()); body.put("email", user.getEmail());
            return ResponseEntity.ok(body);
        } catch (IllegalArgumentException ex) {
            SecurityContextHolder.clearContext();
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", ex.getMessage()));
        }
    }

    @GetMapping("/me")
    public ResponseEntity<?> me(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated())
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("authenticated", false));
        return ResponseEntity.ok(Map.of("authenticated", true, "email", authentication.getName()));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request, HttpServletResponse response, Authentication authentication) {
        new SecurityContextLogoutHandler().logout(request, response, authentication);
        return ResponseEntity.ok(Map.of("message", "Logged out successfully!"));
    }
}

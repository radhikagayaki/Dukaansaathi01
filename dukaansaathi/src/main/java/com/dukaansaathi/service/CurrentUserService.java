package com.dukaansaathi.service;
import org.springframework.security.core.Authentication; import org.springframework.security.core.context.SecurityContextHolder; import org.springframework.stereotype.Service; import com.dukaansaathi.model.User; import com.dukaansaathi.repository.UserRepository;
@Service public class CurrentUserService {
 private final UserRepository userRepository; public CurrentUserService(UserRepository r){userRepository=r;}
 public User getCurrentUser(){Authentication a=SecurityContextHolder.getContext().getAuthentication(); if(a==null||!a.isAuthenticated()||a.getPrincipal()==null||"anonymousUser".equals(a.getPrincipal()))throw new IllegalStateException("Please login first"); return userRepository.findByEmail(a.getName()).orElseThrow(()->new IllegalStateException("Logged-in shopkeeper not found"));}
 public String getCurrentUserId(){return getCurrentUser().getId();}
}

package com.dukaansaathi.config;
import org.springframework.context.annotation.Bean; import org.springframework.context.annotation.Configuration; import org.springframework.security.config.annotation.web.builders.HttpSecurity; import org.springframework.security.config.http.SessionCreationPolicy; import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.security.web.SecurityFilterChain; import org.springframework.security.web.context.HttpSessionSecurityContextRepository; import org.springframework.security.web.context.SecurityContextRepository;
import jakarta.servlet.http.HttpServletResponse;
@Configuration public class SecurityConfig {
 @Bean public PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
 @Bean public SecurityContextRepository securityContextRepository(){return new HttpSessionSecurityContextRepository();}
 @Bean public SecurityFilterChain securityFilterChain(HttpSecurity http,SecurityContextRepository repo)throws Exception{
  http.csrf(csrf->csrf.disable()).securityContext(c->c.securityContextRepository(repo).requireExplicitSave(false)).sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED))
   .authorizeHttpRequests(a->a.requestMatchers("/","/index.html","/login.html","/signup.html","/api/auth/register","/api/auth/login","/error","/favicon.ico","/css/**","/js/**","/images/**").permitAll().anyRequest().authenticated())
   .exceptionHandling(e->e.authenticationEntryPoint((request,response,exception)->response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Authentication required")))
   .formLogin(f->f.disable()).httpBasic(b->b.disable()); return http.build();
 }
}

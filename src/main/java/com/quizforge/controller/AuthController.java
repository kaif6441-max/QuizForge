package com.quizforge.controller;
import com.quizforge.dto.AuthDtos.*; import com.quizforge.model.*; import com.quizforge.repository.UserRepository;
import jakarta.servlet.http.HttpServletRequest; import jakarta.validation.Valid;
import org.springframework.http.*; import org.springframework.security.authentication.*; import org.springframework.security.core.*; import org.springframework.security.core.context.*;
import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.web.bind.annotation.*; import org.springframework.web.server.ResponseStatusException;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final UserRepository users; private final PasswordEncoder encoder; private final AuthenticationManager auth;
 public AuthController(UserRepository u,PasswordEncoder e,AuthenticationManager a){users=u;encoder=e;auth=a;}
 @PostMapping("/register") public UserView register(@Valid @RequestBody Register body){String email=body.email().trim().toLowerCase(); if(users.findByEmail(email).isPresent())throw new ResponseStatusException(HttpStatus.CONFLICT,"Email already registered"); AppUser u=new AppUser();u.setName(body.name().trim());u.setEmail(email);u.setPassword(encoder.encode(body.password()));u.setRole(Role.STUDENT);users.save(u);return view(u);}
 @PostMapping("/login") public UserView login(@Valid @RequestBody Login body,HttpServletRequest request){Authentication a=auth.authenticate(new UsernamePasswordAuthenticationToken(body.email().trim().toLowerCase(),body.password()));SecurityContext context=SecurityContextHolder.createEmptyContext();context.setAuthentication(a);SecurityContextHolder.setContext(context);request.getSession(true).setAttribute("SPRING_SECURITY_CONTEXT",context);AppUser u=users.findByEmail(body.email().trim().toLowerCase()).orElseThrow();return view(u);}
 @GetMapping("/me") public UserView me(Authentication a){if(a==null)throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);return view(users.findByEmail(a.getName()).orElseThrow());}
 private UserView view(AppUser u){return new UserView(u.getId(),u.getName(),u.getEmail(),u.getRole().name());}
}

package com.rhsoftware.backend.web;

import com.rhsoftware.backend.dto.AuthRequest;
import com.rhsoftware.backend.dto.AuthResponse;
import com.rhsoftware.backend.security.JwtService;
import jakarta.validation.Valid;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
  private final AuthenticationManager authenticationManager; private final JwtService jwtService;
  public AuthController(AuthenticationManager authenticationManager, JwtService jwtService){this.authenticationManager=authenticationManager;this.jwtService=jwtService;}
  @PostMapping("/login")
  public AuthResponse login(@Valid @RequestBody AuthRequest request){
    try{
      Authentication auth=authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(),request.getPassword()));
      UserDetails user=(UserDetails) auth.getPrincipal();
      String role=user.getAuthorities().stream().findFirst().map(Object::toString).orElse("ROLE_RH");
      return new AuthResponse(jwtService.generateToken(user),user.getUsername(),role);
    } catch (BadCredentialsException ex){
      throw new IllegalArgumentException("Identifiants invalides");
    }
  }
}
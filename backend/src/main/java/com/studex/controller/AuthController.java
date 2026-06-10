package com.studex.controller;
import com.studex.model.User;import com.studex.repo.UserRepo;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/api/auth") public class AuthController{ private final UserRepo repo; public AuthController(UserRepo repo){this.repo=repo;}
 @PostMapping("/login") public Map<String,Object> login(@RequestBody Map<String,String> body){User u=repo.findByEmail(body.get("email")).filter(x->Objects.equals(x.password,body.get("password"))).orElseThrow(()->new RuntimeException("Invalid login")); return Map.of("token","demo-token","user",u);} 
 @PostMapping("/register") public Map<String,Object> register(@RequestBody User u){u.xp=0;u.level=1;u.streak=0;repo.save(u);return Map.of("token","demo-token","user",u);} 
 @GetMapping("/me") public User me(){return repo.findAll().get(0);} }

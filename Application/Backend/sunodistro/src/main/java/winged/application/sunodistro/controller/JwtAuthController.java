package winged.application.sunodistro.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import winged.application.sunodistro.jwt.JwtHelper;
import winged.application.sunodistro.jwt.JwtRequest;
import winged.application.sunodistro.jwt.JwtResponse;
import winged.application.sunodistro.service.UserService;


@CrossOrigin
@RestController
public class JwtAuthController {

    @Autowired
    private UserService userService;
    @Autowired
    private JwtHelper helper;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody JwtRequest request) {
        try {
            JwtResponse response = userService.login(request);
            return ResponseEntity.ok(response);  // Return the token in the response
        } catch (RuntimeException e) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
    }

}



package com.hospital.management;

import com.hospital.management.AuthRequest;
import com.hospital.management.JwtUtil;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/login")
    public String login(@RequestBody AuthRequest request) {

        // SIMPLE DEMO (later connect DB)
        if ("admin".equals(request.getUsername())
                && "1234".equals(request.getPassword())) {

            return JwtUtil.generateToken(request.getUsername());
        }

        return "Invalid credentials";
    }
}

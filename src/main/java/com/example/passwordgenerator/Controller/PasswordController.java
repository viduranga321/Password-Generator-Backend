package com.example.passwordgenerator.Controller;

import com.example.passwordgenerator.Service.PasswordService;
//import com.example.passwordgenerator.service.PasswordService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@CrossOrigin(origins ="*")
@RestController
@RequestMapping("/api/password")
public class PasswordController {
    private final PasswordService passwordService;

    public PasswordController(PasswordService passwordService) {
        this.passwordService = passwordService;
    }

    @GetMapping("/generate")
    public Map<String, String> generatePassword(@RequestParam(defaultValue = "12") int length) {
        String password = passwordService.generatePassword(length);

        Map<String, String> response = new HashMap<>();
        response.put("password", password);
        return response;
    }
}

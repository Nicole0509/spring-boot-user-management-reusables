package org.example.usermanagementreusables.Controllers;

import org.example.usermanagementreusables.Models.User;
import org.example.usermanagementreusables.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/auth/register")
    public User registerUser(@RequestBody User user) {
         return userService.register(user);
    }

    @GetMapping("/test")
    public String test() {
        return "Test successful!";
    }
}

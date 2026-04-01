package org.example.usermanagementreusables.Controllers;

import org.example.usermanagementreusables.Models.User;
import org.example.usermanagementreusables.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {
         return userService.register(user);
    }

    @PostMapping("/login")
    public String login (@RequestBody User user) {
        return userService.verify(user);
    }

}

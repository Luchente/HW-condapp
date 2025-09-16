package ru.netology.condapp.web;

import ru.netology.condapp.profile.SystemProfile;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/") // можно и убрать — см. ниже альтернативу
public class ProfileController {
    private final SystemProfile profile;

    public ProfileController(SystemProfile profile) {
        this.profile = profile;
    }

    @GetMapping("/profile")
    public String getProfile() {
        return profile.getProfile();
    }
}
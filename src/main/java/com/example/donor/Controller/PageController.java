package com.example.donor.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class PageController {

    @GetMapping("/")
    public String homePage() {
        return "index"; // loads index.html from templates
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register"; // loads register.html from templates
    }
    
    @GetMapping("/dashboard")
    public String dashboardPage() {
        return "dashboard";  // dashboard.html file render karega
    }
    
    @GetMapping("/profile")
    public String profilePage() {
        return "profile";  // profile.html file render karega
    }
    
    @GetMapping("/profile-new")
    public String newProfilePage() {
        return "profile-new";  // New enhanced profile page
    }
    
    @GetMapping("/search")
    public String searchPage() {
        return "search";  // search.html 
    }
    
    @GetMapping("/donor/profile/{id}")
    public String donorProfilePage(@PathVariable Long id) {
        return "donor-profile";  // donor-profile.html fil
    }

      @GetMapping("/login-here")
    public String loginpage() {
        return "login-here";  // login-here.html file
    }
    
}


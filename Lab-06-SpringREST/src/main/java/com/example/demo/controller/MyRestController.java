package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestParam;  
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class MyRestController {

  @GetMapping(path="/")
  public String getRoot() {
      return "Good day!";
  }

  // curl.exe -X POST -H "Content-Type: application/json" -d "{\"{data}\": \"value123\"}" http://localhost:8080/say-hi-back
  @PostMapping(path="/say-hi-back")
  public String say_hi_back(@RequestParam(value = "data", // @RequestBody  @RequestParam
    defaultValue = "Enjoy your day!\n") String data) {
    return "Echo: " + data;
  }

  @PostMapping(path="/email-address-valid")
  public String isEmailValid(@RequestParam(value = "email") String email) {
    String data = "";
    if (email.contains("@") && email.contains(".")) {
      data = "Valid email address.";
    } else {
      data = "Invalid email address.";
    }   
    return "Email check: " + email + " is " + data + "\n";
  }
  @PostMapping("/password-quality")
  public String passwordQuality(@RequestParam("password") String password) {
    int score = 0;
    if (password.length() >= 8) score = score + 1;
    if (password.length() >= 12) score = score + 1;
    if (password.matches(".*[A-Z].*")) score = score + 1;
    if (password.matches(".*[a-z].*")) score = score + 1;
    if (password.matches(".*[0-9].*")) score = score + 1;
    if (password.matches(".*[^A-Za-z0-9].*")) score = score + 1;
    if (score <=3){
      return "Password Quality: Weak (score" + score + "/6)";
    }
    else if (score <=4){
      return "Password Quality: Medium (score " + score + "/6)";
    }
    else{
      return "Password Quality: Strong (score " + score + "/6)";
    }
  }
}

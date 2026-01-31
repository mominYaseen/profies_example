package com.example.profiles_example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/controller/feature")
public class ControllerFeature {

  @GetMapping("/get")
  public String m() {
    return "hello World from conterller feature";
  }

}

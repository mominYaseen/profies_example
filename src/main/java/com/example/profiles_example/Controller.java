package com.example.profiles_example;

import javax.print.DocFlavor.STRING;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/controller")
public class Controller {

  @GetMapping("/get")
  public String m(){
    return "hello World lljadljf";
  }
  
}

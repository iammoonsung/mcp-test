package gg.sola.cvs.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class LoginController {

    @GetMapping("/")
    public String mainP() {
        return "Main Controller";
    }

//    @PostMapping("/login")
//    public String mainP() {
//        return "Main Controller";
//    }

}

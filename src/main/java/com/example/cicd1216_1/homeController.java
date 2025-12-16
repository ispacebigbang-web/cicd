package com.example.cicd1216_1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class homeController {
    @GetMapping("/hicicd")
    public String hicicd(){
        return "hicicd 1216^^";



    }
    @GetMapping("/hicicd2")
    public String hicicd2() {
        return "hicicd ㅗ1216hㅗ";
    }
}

package org.example.springboot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping("/hello")
    public JSONResponse hello(){
//        return "Hello World!";
        return new JSONResponse("Hello World!");
    }

    @PostMapping("/hello")
    public JSONResponse helloPost(@RequestBody String name){
        return new JSONResponse("Hello " + name + "!");
    }
}

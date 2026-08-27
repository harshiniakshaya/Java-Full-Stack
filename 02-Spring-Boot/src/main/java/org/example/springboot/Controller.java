package org.example.springboot;

import org.springframework.web.bind.annotation.*;

@RestController
public class Controller {

    @GetMapping("/hello")
    public JSONResponse hello(){
//        return "Hello World!";
        return new JSONResponse("Hello World!");
    }

    @GetMapping("/hello/{name}")
    public JSONResponse helloParam(@PathVariable String name){
        return new JSONResponse("Hello " + name + "!");
    }

    @PostMapping("/hello")
    public JSONResponse helloPost(@RequestBody String name){
        return new JSONResponse("Hello " + name + "!");
    }

}

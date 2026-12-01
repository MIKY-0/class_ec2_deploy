package com.newtenco.class_ec2_deploy;

import org.springframework.web.bind.annotation.GetMapping;

public class HelloController {
    @GetMapping("/hello")
    public String helloEc2() {
        return "Hello CI/CD";   // Hello EC2 v1.1 → Hello CI/CD
    }

}

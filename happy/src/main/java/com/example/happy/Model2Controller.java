package com.example.happy;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Model2Controller {
    @GetMapping("/mymodel2")
    public Model2 sampleData()
    {
        Model2 m = new Model2();
        m.setColor("Blue");
        m.setName("Rajini");
        return m;
    }
}

package com.BMICalculator.Controller;

import com.BMICalculator.Service.BMIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BMIController {

    @Autowired
    private BMIService service;

    @GetMapping("/find")
    public String find(@RequestParam double weight, @RequestParam double height){
        double bmi = service.calculateBMI(weight, height);
        String result = service.ans(bmi);
        return result;
    }
}

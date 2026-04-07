package com.BMICalculator.Service;

import org.springframework.stereotype.Service;

@Service
public class BMIService {

    public String ans(double bmi){
        if(bmi < 18.5){
            return "under Weight";
        }
        else if(bmi >= 18.5 && bmi < 24.9){
            return "Normal";
        }
        else if(bmi >= 24.9 && bmi < 30){
            return "Over Weight";
        }
        else{
            return "Obese";
        }
    }

    public double calculateBMI(double weight, double height){
        double bmi = weight / (height*height);
        return bmi;
    }
}

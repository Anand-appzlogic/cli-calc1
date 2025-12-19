package com.calculator.calculator_cl;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
@AllArgsConstructor
@Getter
@Setter

public class Addition {
	
	private double a;
    private double b;
    
    public double calculate() {
        return a + b;
    }
	

}

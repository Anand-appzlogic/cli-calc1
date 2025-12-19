package com.calculator.calculator_cl;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Multiplication {
	private double a;
    private double b;

    public double calculate() {
        return a * b;
    }

}

package com.calculator.app;
import com.calculator.operations.Calculator;
import com.calculator.internal.Validator;
import com.calculator.model.Result;
public class Launch {

    public static void main(String[] args) {
        System.out.println(Calculator.sumar(2,4));
        System.out.println(Calculator.calculate(2,4));
        Result res = Calculator.calculate(1,2);
        System.out.println(res);
    }
}

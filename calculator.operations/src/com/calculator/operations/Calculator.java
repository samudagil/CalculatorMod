package com.calculator.operations;

import com.calculator.audit.Audit;
import com.calculator.model.Result;
import com.calculator.internal.Validator;

public class Calculator {
    public static int sumar (int a, int b){

        if (!Validator.isPositive(a) || !Validator.isPositive(b)){
            throw new IllegalArgumentException();
        }
                return a + b;

    }

    public static Result calculate(int a, int b){
        return new Result (sumar(a , b));
    }
    public static Result calculate(int a, int b, String msg){
        Audit.log(msg);
        return new Result (sumar(a , b));
    }
}

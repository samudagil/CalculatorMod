package com.calculator.operations;

import com.calculator.audit.Audit;
import com.calculator.model.Result;
import com.calculator.internal.Validator;

public class Calculator {

    private String version = "1.0";

    private String getSecret () {
        return "Secreto version: " + version + " -> duermo en pelotas";
    }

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
        if (ModuleLayer.boot().findModule("calculator.audit").isPresent()) {
        Audit.log(msg);
        }
        else {
            System.out.println("El modulo de auditoria no esta disponible");
        }
        return new Result (sumar(a , b));
    }
}

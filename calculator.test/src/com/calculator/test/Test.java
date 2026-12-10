package com.calculator.test;

import com.calculator.operations.Calculator;
import com.calculator.model.Result;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class Test {

    public Result res;

    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {

        Calculator calc = new Calculator();
        Method calcSecret = calc.getClass().getDeclaredMethod("getSecret");
        calcSecret.setAccessible(true);
        System.out.println(calcSecret.invoke(calc));
        System.out.println(Calculator.sumar(2,4));

    }
}

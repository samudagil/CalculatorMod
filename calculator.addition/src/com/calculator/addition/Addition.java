package com.calculator.addition;

import com.calculator.spi.Operation;

public class Addition implements Operation {
    @Override
    public String getName() {
//      return "Addition";
    return "+";
    }

    @Override
    public int execute(int a, int b) {
        return a + b;
    }
}

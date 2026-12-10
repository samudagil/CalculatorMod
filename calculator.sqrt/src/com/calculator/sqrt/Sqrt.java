package com.calculator.sqrt;
import com.calculator.spi.Operation;

public class Sqrt implements Operation {

//    public double raiz(int a, int b){
//        return Math.sqrt(a * b);
//    }

    @Override
    public String getName() {
//        return getClass().getSimpleName();
    return "\\";
    }

    @Override
    public int execute(int a, int b) {

        if (a < 0) {
            throw new IllegalArgumentException(
                    "No se puede calcular la raiz cuadrada de un numero negativo"
            );
        }

        return (int) ((b % 2 == 0) ? Math.sqrt(a) : Math.cbrt(b));
    }
}

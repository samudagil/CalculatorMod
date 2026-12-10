package com.calculator.app;
import com.calculator.operations.Calculator;
import com.calculator.internal.Validator;
import com.calculator.model.Result;
import com.calculator.spi.Operation;

import java.util.ServiceLoader;

public class Launch {

    public static Integer serviceExec (int a, int b, String operationType){
/*        ServiceLoader<Operation> loader = ServiceLoader.load(Operation.class);


        for (Operation op:loader){
            if (op.getName().equals(operationType)) return op.execute(a,b);
//            System.out.println(op.getName());
//            System.out.println(op.execute(5,6));
        }
        //return null;*/

        return ServiceLoader.load(Operation.class).stream()
                .map(p -> p.get())
                .filter(op -> op.getName().equals(operationType))
                .map(op -> op.execute(a,b))
                .findFirst()
                .orElse(null);
    }

    public static void main(String[] args) {
//        System.out.println(Calculator.sumar(2,4));
//        System.out.println(Calculator.calculate(2,4));
//        Result res = Calculator.calculate(1,2);
//        System.out.println(res);

//    Result res;
//
//    if (args.length > 0){
//        res = Calculator.calculate(10,10,args[0]);
//    }
//    else {
//        res = Calculator.calculate(10,15);
//    }
//        System.out.println(res.value());

        Integer result = serviceExec(234,12,"+");
        if(result!=null) System.out.println("El resultado es "+result);
        else System.out.println("No hay una operación de ese tipo");
    }
}

module calculator.operations {
    exports com.calculator.operations to calculator.app, calculator.test;
    exports com.calculator.internal;

    requires transitive calculator.model;
    requires static transitive calculator.audit;
}
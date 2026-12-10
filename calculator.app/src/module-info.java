module calculator.app {
    requires transitive calculator.operations;
    requires calculator.spi;
    uses com.calculator.spi.Operation;
}
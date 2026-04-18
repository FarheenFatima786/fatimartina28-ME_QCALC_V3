package com.crio.qcalc;

public class App {
    public String getGreeting() {
        return "Hello World!";
    }

    public static void main(String[] args) {
        System.out.println(new App().getGreeting());
        System.out.println("Starting QCalc..");
        StandardCalculator calc = new StandardCalculator();
        calc.add(1, 2); 
        calc.printResult();
        calc.clearResult();
        calc.printResult();

        calc.subtract(1, 2);
        calc.printResult();
        calc.clearResult();
        calc.printResult();

        calc.multiply(1, 2);
        calc.printResult();
        calc.clearResult();
        calc.printResult();

        calc.divide(2, 1);
        calc.printResult();
        calc.clearResult();
        calc.printResult();
        }
}

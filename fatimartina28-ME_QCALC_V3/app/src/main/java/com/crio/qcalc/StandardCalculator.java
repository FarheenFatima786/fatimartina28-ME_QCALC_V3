package com.crio.qcalc;

public class StandardCalculator {

    public static void getVersion()
    {
        System.out.println("Standard Calculator 1.0");
    }

    private int result;  
 
    private void setResult(int value) 
    {
        this.result = value;
    }

    public int getResult() 
    {
        return result; 
    } 

    public void clearResult()
    {
        result = 0;
    }
    public void printResult()
    {
        System.out.println("Standard calculator result is : "+getResult());
    }
    public void add(int num1, int num2)
    {
        int sum = num1+num2;
        setResult(sum); 
        getResult(); 
    }
    public void subtract(int num1, int num2)
    {
        int sub = num1 - num2;
        setResult(sub); 
        getResult();
}
    public void multiply(int num1, int num2)
    {
        int mul = num1 * num2;
         setResult(mul); 
        getResult();

    }
    public void divide(int num1, int num2)
    {
        int div = num1/num2;
         setResult(div); //initial
        getResult();
    }
}

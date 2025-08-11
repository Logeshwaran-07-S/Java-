/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author student
 */
interface MathOperation{
    int operation(int a,int b);
}
public class NewClass34 {
    public static void main(String[]args){
        MathOperation Addition=(a,b)->a+b;
        MathOperation Subtract=(a,b)->a-b;
        MathOperation Division=(a,b)->a/b;
        MathOperation Multiplication=(a,b)->a*b;
        System.out.println("Addition"+ ": "+Addition.operation(15,25));
        System.out.println("Subtract"+ ": "+Subtract.operation(50,-50));
        System.out.println("Division"+": "+ Division.operation(20,10));
        System.out.println("Multiplication"+": "+ Multiplication.operation(11, 7));
    }
}

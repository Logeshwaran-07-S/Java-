/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package works;

/**
 *
 * @author student
 */
class power{
    static int math(int numb){
        return numb*numb;
    }
}
public class NewClass52 {
    public static void main(String[]args){
        int out=power.math(25);
        System.out.println("sqr of the number"+" "+out);
    }
}

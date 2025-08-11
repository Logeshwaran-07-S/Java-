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
class statblock{
     static String name;
    static{
        name="apple";
        System.out.println("Static block is"+" "+name);
    }
    static void show(){
            System.out.println("Static call is"+" "+name);
}
}
public class NewClass53 {
    public static void main(String[]args){
        statblock.show();
    }
}
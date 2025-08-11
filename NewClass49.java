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
class car{
    void tip(){
        System.out.println("Car..");
    }
}
class bike extends car{
    void kip(){
        System.out.println("bike..");
    }
}
class cat extends car{
    void vhip(){
        System.out.println("meow..");
    }
}
public class NewClass49 {
    public static void main(String[]args){
        bike hi=new bike();
        cat me=new cat();
        hi.tip();
        hi.kip();
        me.tip();
        me.vhip();
    }
}

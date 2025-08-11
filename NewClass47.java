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
class animal{
    void eat(){
            System.out.println("tiger");
}
}
class dog extends animal{
    void barks(){
        System.out.println("dog is barking");
    }
}
public class NewClass47{
    public static void main(String[]args){
        dog hi=new dog();
        hi.eat();
        hi.barks();
        
    }
}
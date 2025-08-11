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
class vegetable{
    void eat(){
        System.out.println("Carrot..");
    }
}
class fruits extends vegetable{
    void play(){
        System.out.println("Apple..");
    }
}
class puppy extends fruits{
    void kick(){
        System.out.println("Puppy..");
    }
}
public class NewClass48 {
    public static void main(String[]args){
        puppy li=new puppy();
        li.eat();
        li.kick();
        li.play();
    }
}

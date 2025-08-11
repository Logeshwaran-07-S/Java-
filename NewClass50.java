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
interface Animal{
    void eat();
}
interface Playable{
    void play();
}
class loop implements Animal,Playable{
    public void eat(){
        System.out.println("Lion...");
    }
    public void play(){
        System.out.println("Cricket...");
    }
}
public class NewClass50 {
    public static void main(String[]args){
        loop ma=new loop();
        ma.eat();
        ma.play();
    }
}

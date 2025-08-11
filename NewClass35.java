/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author student
 */
import java.util.function.Consumer;
class Printer{
    public void click(String Message){
        System.out.println(Message);
    }
}
public class NewClass35 {
    public static void main(String[]args){
        Printer print=new Printer();
        Consumer<String> hi=print::click;
        hi.accept("hi welcome to java world");               
    }
}
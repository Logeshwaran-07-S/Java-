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
class Utility{
    public static void print(Integer number){
        System.out.println(number);
    }
}
public class NewClass36 {
    public static void main(String[]args){
        Consumer<Integer> consumer=Utility::print;
        consumer.accept(07);
    }
}
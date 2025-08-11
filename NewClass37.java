/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author student
 */
import java.util.Arrays;
import java.util.List;
public class NewClass37 {
    public static void main(String[]args){
        List<String> net=Arrays.asList("Luke","Dustin","Mike");
        System.out.println(net);
        net.forEach(System.out::println);
    }
}
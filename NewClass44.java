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
public class NewClass44{
    public static void main(String[]args){
        Integer[] li={2,8,85,9,5,8,5,8,2,8,8,5,8,2,8};
        Arrays.stream(li).sorted().toArray();
        System.out.println(Arrays.toString(li));
    }
}

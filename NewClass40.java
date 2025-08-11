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
import java.util.Collections;
public class NewClass40 {
    public static void main(String[]args){
        Integer[]num={27,29,19,9};
        Arrays.sort(num,Collections.reverseOrder());
        System.out.println(" descending Sorted form"+Arrays.toString(num));
    }
}
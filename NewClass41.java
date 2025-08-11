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
public class NewClass41 {
    public static void main(String[]args){
        String[]wrd={"Car","Bike","Aircraft","Yatche"};
        Arrays.sort(wrd,Collections.reverseOrder());
        System.out.println(" descending Sorted form"+Arrays.toString(wrd));
    }
}
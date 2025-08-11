/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author student
 */
import java.util.Vector;
public class NewClass24 {
    public static void main(String[]args){
        Vector<String> n=new Vector<>();
//        for(int i=0;i<2;i++){
//            if n(-1){
//                break;
            
            n.add("Carrot");
            n.add("Apple");     
            System.out.println(n);
            n.remove("Carrot");
            System.out.println(n);
            n.add("Cherry");
            System.out.println(n);
//            }
//        }        
    }
}
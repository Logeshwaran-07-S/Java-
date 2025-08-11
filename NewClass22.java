/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author student
 */
import java.util.TreeMap;
public class NewClass22 {
    public static void main(String[]args){
        TreeMap<String,String> j=new TreeMap<>();
        j.put("Fruit","Cherry");
        j.put("Vegegtable","Carrot");
        System.out.println(j);
        j.remove("Fruit");
        System.out.println(j);
        System.out.println(j.replace("vegetable", "Carrot"));
        j.put("Fruit","Apple");
        System.out.println(j);
    }
}

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author student
 */
import java.util.HashMap;
import java.util.Map;
public class NewClass45 {
    public static void main(String[]args){
        HashMap <Integer,String> net=new HashMap<>();
        net.put(1 ,"stop");
        net.put(2 ,"wait");
        net.put(3 ,"go");
        for(Map.Entry<Integer,String>entry:net.entrySet()){
            System.out.println(entry.getKey() + entry.getValue());
        }
    }
}

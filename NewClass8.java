


/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author student
 */
public class NewClass8 {
    public static void main(String[]arg){
     try{
         String t=null;
         int length=t.length();
         System.out.println(t);
     }catch(NullPointerException e){
         System.out.println("can't perform operation on null object");
     }
     }   
}

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author student
 */
public class NewClass9 {
    public static void main(String[]args){
        try{
            int[]n ={1,2,5,3};
            System.out.println(n[2]);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("error:trying to access number whic is not avil");
        }
    }
}

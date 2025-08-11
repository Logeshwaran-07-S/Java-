/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author student
 */
class book{
    String bkname;   //inserted manualy
    static String authname="APJAdbul kalam"; //cannot be cahnged 
    book(String bkname){
    }
    void disp(){
        System.out.println(bkname+"is written by"+" "+authname);
    }
}
public class NewClass46 {
    public static void main(String[]args){
        book m1=new book("60");
        book m2=new book("96");
        
        
        m1.disp();
        m2.disp();
        
        
        book.authname="ShakeSphere";
        m1.disp();
        m2.disp();
    }
}
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package works;

/**
 *
 * @author student
 */
class calc{
    int multi(int h,int l){
        return h*l;
    }
    double multi(double h,double l){
        return h*l;
    }
}
public class NewClass55 {
    public static void main(String[]args){
        calc me=new calc();
        System.out.println("final value"+me.multi(50,60));
        System.out.println("final value"+me.multi(10.2,50.2));
    }
}

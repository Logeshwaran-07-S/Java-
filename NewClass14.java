/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author student
 */
public class NewClass14 extends Thread{
    public void run(){
        System.out.println("Thread is running using Start");
    }
    public static void main(String[]args){
        Thread a=new Thread();
        a.start();
    }
}

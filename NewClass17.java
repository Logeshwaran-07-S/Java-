/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author student
 */
public class NewClass17 extends Thread {
    public void run(){
        System.out.println("Thread is running using Star function");
    }
    public static void main(String[]args){
        Thread a=new Thread();
        a.start();
//        a.join();
    }
}

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author student
 */
public class NewClass13 implements Runnable {
    public void run(){
        System.out.println("Thread is running using Runnable interface");
    }
    public static void main (String[]args){
        Thread a=new Thread(new NewClass13());
        a.start();
    }
}
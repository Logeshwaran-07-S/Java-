/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author student
 */
class Counters{
    int count=0;
    void increment(){
        count++;
    }
}
public class NewClass16 {
    public static void main(String[]args) throws InterruptedException{
        Counters c=new Counters();
        Thread t1=new Thread(()->{
            for(int i=0;i<100;i++){
                c.increment();
            }
            
        });
    
    Thread t2=new Thread(()->{
        for(int i=0;i<100;i++){
            c.increment();
        }
    });
    
    t1.start();
    t2.start();
    t1.join();
    t2.join();
        System.out.println("Final Count(with Sync):"+c.count);
}
}

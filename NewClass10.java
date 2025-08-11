/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author student
 */

    class kartraceageException extends Exception{
        public kartraceageException(String message){
            super(message);
        }
    }
public class NewClass10 {
        static void ages(int age)throws kartraceageException{
            if(age<10){
                throw new kartraceageException("age shoul be 10 above");
            }else{
                System.out.println("Age is valid");
            }
        }
        public static void main(String[]args){
            try{
                ages(18);
            }catch(kartraceageException e){
                System.out.println("caught exception"+e.getMessage());
            }
        }
    }

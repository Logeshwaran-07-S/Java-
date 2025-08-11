/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author student
 */
import java.io.*;
public class NewClass27 {
    public static void main(String[]args)throws IOException{
        DataOutputStream det=new DataOutputStream(new FileOutputStream("imp.txt"));
        det.write(27);
        det.writeDouble(27.752);
        det.close();
        System.out.println("Succesfully");
    }
}
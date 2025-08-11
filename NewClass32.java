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
public class NewClass32 {
       public static void main(String[]args)throws IOException{
        BufferedWriter br=new BufferedWriter(new FileWriter("int.txt"));
        br.write("hi welcome to java world");
        br.newLine();
        br.close();
        System.out.println("done");
    }
}
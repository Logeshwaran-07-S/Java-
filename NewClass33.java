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
public class NewClass33 {
    public static void main(String[]args)throws IOException{
        RandomAccessFile amp= new RandomAccessFile("int.txt","rw");
        amp.writeUTF("WELCOME O JAVA");
        amp.seek(0);
        String line=amp.readUTF();
        System.out.println("FROM FILE:"+" "+line);
        amp.close();
    }
}
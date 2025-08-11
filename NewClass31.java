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
public class NewClass31 {
    public static void main(String[]args) throws IOException{
        BufferedReader bg=new BufferedReader(new FileReader("int.txt"));
        String line;
        while((line=bg.readLine())!=null){
            System.out.println(line);
        }
        bg.close();
        
    }
}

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
public class NewClass29 {
    public static void main(String[]args) throws IOException{
        DataInputStream dis=new DataInputStream(new FileInputStream ("int.txt"));
        int number=dis.readInt();
        double value=dis.readDouble();
        dis.close();
        System.out.println("READ VALUES"+number+","+value);
        System.out.println("ok");
    }
}

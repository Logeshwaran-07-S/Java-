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
import java.util.Scanner;
public class NewClass28 {
    public static void main(String[]args) throws FileNotFoundException{
        File open=new File("imp.txt");
        Scanner scan=new Scanner(open);
        while(scan.hasNextLine()){
            System.out.println("FROM FILE"+open+","+scan);
            System.out.println("ok");
        }
        scan.close();
    }
}

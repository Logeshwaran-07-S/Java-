/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author student
 */
import javax.swing.*;
import java.awt.*;
public class NewClass26 {
    public static void main(String[]args){
        JFrame frame=new JFrame("Simple Programm");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400,300);
        JPanel panel=new JPanel();
        panel.setLayout(new GridLayout(8,3,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        panel.add(new JLabel("Enter Name"));
        JTextField textfield=new JTextField();
        panel.add(textfield);
        panel.add(new JLabel("Select country"));
        String[] Countries={"USA","CANADA","UK"};
        JComboBox<String> comboBox =new JComboBox<>(Countries);
        panel.add(comboBox);
        panel.add(new JLabel("select gender"));
        JPanel radiopanel=new JPanel();
        ButtonGroup group=new ButtonGroup();
        JRadioButton male=new JRadioButton("male");
        JRadioButton female=new JRadioButton("female");
        group.add(male);
        group.add(female);
        radiopanel.add(male);
        radiopanel.add(female);
        panel.add(radiopanel);
        panel.add(new JLabel(""));
        JButton submitButton=new JButton("SUBMIT");
        
    }
}
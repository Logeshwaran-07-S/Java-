/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author student
 */

class Box<T>{
    private T value;
    public void setvalue(T value){
        this.value=value;
    }
    public T getvalue(){
        return value;
    }
}
public class NewClass25 {
    public static void main(String[]args){
        Box<Integer> a=new Box<>();
        a.setvalue(10);
        System.out.println();
        Box<String> l=new Box<>();
        System.out.println(a.getvalue());
    }
}
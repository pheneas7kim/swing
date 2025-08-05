/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package app1;

/**
 *
 * @author vinnie
 */
import javax.swing.JOptionPane;
import java.util.Scanner;
public class App1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //Scanner scanner =new Scanner(System.in);
       String input = JOptionPane.showInputDialog("Enter your marks hare:");
       int marks =Integer.parseInt(input);
       if(marks < 0 ||  marks >100){
       JOptionPane.showMessageDialog(null,"inalid marks please enter the valid ");
       return;
       }
       if(marks >=90){
       JOptionPane.showMessageDialog(null,"A");}
       else if(marks >=80){
       JOptionPane.showMessageDialog(null ,"B");}
        
       else if(marks >=70){
       JOptionPane.showMessageDialog(null ,"c");}
       else if(marks >=60){
       JOptionPane.showMessageDialog(null ,"D");}
       else if(marks <=50){
       JOptionPane.showMessageDialog(null ,"f");}
       else{
       JOptionPane.showMessageDialog(null,"invalid grade");}
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;
import Metodo.Metodo;
import javax.swing.*;
public class Main {
    public static void main (String args[]){
    String Entrada;
    
    Metodo m = new Metodo();
    
    Entrada = JOptionPane.showInputDialog("Digite um palavra para inverter");
    
    String Textoinv = m.inversao(Entrada);
    System.out.println("TEXTO NORMAL = > " + Entrada + "\n TEXTO INVERTIDO => " + Textoinv);
    
    
    }
}

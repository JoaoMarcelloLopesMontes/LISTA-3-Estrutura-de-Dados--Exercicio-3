/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Metodo;


public class Metodo {
    public Metodo(){
    super();
    }
    
    public String inversao(String texto){
  
        // Se a string estiver vazia ou tiver apenas 1 caractere
        // isso significa que ela já está invertida, então retornamos ela mesma.
        if (texto.length() <= 1) {
            return texto;
        }

        // (n em função do termo anterior):
        // A inversão de uma string é
        // último caractere + inversão do restante da string (sem o último caractere)
        return texto.substring(texto.length() - 1) 
               + inversao(texto.substring(0, texto.length() - 1));
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

/**
 *
 * @author sebas
 */
import java.util.Scanner;

public class Vista {
    private Scanner scanner;
    
    public Vista() {
        scanner = new Scanner(System.in);
    } 
    
    //pedir datos 
    
    public long pedirNumero(){
        System.out.println("Ingrese el numero: ");
        return scanner.nextLong();
    }
    
    
    //resultado final
    public void mostrarDigitos(long digitos){
        System.out.println("la cantidad de digitos del numero son: " + digitos);
    }
}

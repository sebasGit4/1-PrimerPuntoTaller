/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.contardigitos;

/**
 *
 * @author sebas
 */
import Vista.Vista;
import Modelo.DigitosModelo;

public class App {

    public static void main(String[] args) {
        //instanciar
        Vista vista = new Vista();
        DigitosModelo modelo = new DigitosModelo();

        //pedir datos
        long numero = vista.pedirNumero();

        //enviar los datos al modelo   
        modelo.setNumero(numero);

        // CALCULAR la cantidad de dígitos
        long cantidadDigitos = modelo.contarDigitos(modelo.getNumero());

        // Mostrar resultado final
        vista.mostrarDigitos(cantidadDigitos);  
    }
}

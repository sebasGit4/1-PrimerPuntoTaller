/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author sebas
 */
public class DigitosModelo {

    private long numero;

    public DigitosModelo() {
    }

    public DigitosModelo(long numero) {
        this.numero = numero;
    }

    public long getNumero() {
        return numero;
    }

    public void setNumero(long numero) {
        this.numero = numero;
    }

    //metodo para calcular digitos 
    public long contarDigitos(long numero) {
        if (numero == 0) {
            return 1;
        }
        
        long contador = 0;

        while (numero > 0) {
            numero = numero / 10;
            contador++;
        }

        return contador;
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author sebas
 */
public class DigitosModeloTest {
    
    public DigitosModeloTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of getNumero method, of class DigitosModelo.
     */
    @Test
    public void testGetNumero() {

    }

    /**
     * Test of setNumero method, of class DigitosModelo.
     */
    @Test
    public void testSetNumero() {
    }

    /**
     * Test of contarDigitos method, of class DigitosModelo.
     */
    @Test
    public void testContarDigitos() {
        System.out.println("contarDigitos");
        long numero = 0L;
        DigitosModelo instance = new DigitosModelo();
        long expResult = 1L;
        long result = instance.contarDigitos(numero);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
    }
    
}

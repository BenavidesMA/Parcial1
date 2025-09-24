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
 * @author Miguel
 */
public class CalculoNotasTest {
    private final CalculoNotas operacion = new CalculoNotas(2,3);
    
    @Test
    
    public void calcularDefinitivaValido(){
        System.out.println("Prueba de calcular definitiva valida");
        double resultado = operacion.calcularDefinitva();
        double definitiva = (2 * 0.55) + (3 * 0.45);
        assertEquals(Math.round(definitiva * 10.0) / 10.0, resultado);
    }
    
    @Test
    public void calcularDefinitivaInvalido(){
        System.out.println("Prueba de calcular definitiva invalida");
        double resultado = operacion.calcularDefinitva();
        double definitiva = (4 * 0.55) + (3 * 0.45);
        assertEquals(Math.round(definitiva * 10.0) / 10.0, resultado);
    }
    
    
    
}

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
public class DefinitivasTest {
    private final Definitivas def = new Definitivas(3.4);
    
    @Test
    public void definitivaValida(){
    System.out.println("Prueba de la definitiva valida");
    double definitiva = def.getDefinitivas();
    
    assertEquals(3.4, definitiva);
    }
    
    @Test
    public void definitivaInvalida(){
    System.out.println("Prueba de la definitiva invalida");
    double definitiva = def.getDefinitivas();
    
    assertEquals(2, definitiva);
    }
    
}

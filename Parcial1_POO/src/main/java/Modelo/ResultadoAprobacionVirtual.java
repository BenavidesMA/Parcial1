/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Miguel
 */
public class ResultadoAprobacionVirtual extends ResultadoAprobacion{
    
    @Override
    
    public String positivoAprobacion() {
        String aprueba = " (APRUEBA M.VIRTUAL)";
        return aprueba;
    }

    @Override
    public String negativoAprobacion() {
        String noAprueba = " (NO APRUEBA M.VIRTUAL)";
        return noAprueba;
    }
    
}

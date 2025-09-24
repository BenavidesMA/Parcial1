/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Miguel
 */
public class CalculoNotas {

    double notaDes;
    double notaMat;

    public CalculoNotas(double notaDes, double notaMat) {
        this.notaDes = notaDes;
        this.notaMat = notaMat;
    }
    
    public double calcularDefinitva() {
        double definitiva = (notaDes * 0.55) + (notaMat * 0.45);
        double notaRedondeada = Math.round(definitiva * 10.0) / 10.0;
        return notaRedondeada;
    }
}

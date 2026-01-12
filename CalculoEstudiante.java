/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modularidadmejorado;

/**
 *
 * @author labesp
 */
// Principio Aplicado: - L - Liskov Substitution Principle (LSP)
public class CalculoEstudiante extends Estudiante implements CacularPromedio, Aprueba, PuntoExtra, ImprimirDatos{
    //Método heredado de la interfaz CalcularPromedio
    @Override
    public double calculoPromedio(double[] notas) {
        double suma = 0;
        for (int i = 0; i < notas.length; i++) {
            suma = suma + notas[i];
        }
        return suma/notas.length;
    }
    //Método heredado de la interfaz Aprueba
    @Override
    public boolean aprueba(double promedio) {
        return promedio >= 14;
    }
    //Método heredado de la interfaz PuntoExtra
    @Override
    public double extra(double promedio) {
        return promedio +1;
    }
    //Método heredado de la interfaz ImprimirDatos
    @Override
    public void imprimir(Estudiante e, double promedio, boolean aprobado) {
        System.out.println("Estudiante: " + e.nombre);
        System.out.println("Promedio: " + promedio);
        System.out.println("Estado: " + (aprobado ? "Aprobado": "Reprobado"));
    }
}
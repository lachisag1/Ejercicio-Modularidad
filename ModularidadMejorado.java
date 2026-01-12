/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package modularidadmejorado;
import java.util.Scanner;
/**
 *
 * @author labesp
 */
public class ModularidadMejorado {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        CalculoEstudiante estudiante = new CalculoEstudiante();
        //Ingresar Nombre
        System.out.println("Ingrese el nombre del estudiante: ");
        estudiante.nombre = sc.nextLine();
        // Ingresar cantidad de notas
        System.out.println("Ingrese la cantidad de notas a registrar: ");
        int n = sc.nextInt();
        
        double[]notas = new double[n];
        //Ingresar Notas
          for (int i = 0; i < n; i++) {
            System.out.print("Ingrese la nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }
        //Calcular promedio
        double promedio = estudiante.calculoPromedio(notas);
        //Aplicar punto extra
        promedio = estudiante.extra(promedio);
        //Verificar aprobación
        boolean aprobado = estudiante.aprueba(promedio);
        //Imprimir los resultados
        estudiante.imprimir(estudiante, promedio, aprobado);
    }
}

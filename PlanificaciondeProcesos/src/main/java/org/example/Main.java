package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Proceso> procesos = new ArrayList<>();


        System.out.println("--------------------PLANIFICADOR DE PROCESOS POR PRIORIDAD--------------------");


        // Solicitar cantidad de procesos
        System.out.print("¿Cuántos procesos desea ingresar? ");
        int cantidadProcesos = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer

        System.out.println();

        // Ingresar datos de cada proceso
        for (int i = 0; i < cantidadProcesos; i++) {
            System.out.println("--- Proceso " + (i + 1) + " ---");

            System.out.print("Nombre del proceso: ");
            String nombre = scanner.nextLine();

            System.out.print("Ráfaga CPU: ");
            int rafaga = scanner.nextInt();

            System.out.print("Tiempo de llegada: ");
            int llegada = scanner.nextInt();

            System.out.print("Prioridad (menor número = mayor prioridad): ");
            int prioridad = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            // Crear y agregar proceso
            Proceso proceso = new Proceso(nombre, rafaga, llegada, prioridad);
            procesos.add(proceso);

            System.out.println();
        }

        // Ejecutar el planificador
        PlanificadorPrioridad planificador = new PlanificadorPrioridad(procesos);
        planificador.ejecutar();

        scanner.close();
    }
}
package org.example;


import java.util.ArrayList;
import java.util.List;


public class PlanificadorPrioridad {
    private List<Proceso> procesos;
    private List<Proceso> procesosOrdenados;

    public PlanificadorPrioridad(List<Proceso> procesos) {
        this.procesos = procesos;
        this.procesosOrdenados = new ArrayList<>();
    }

    // Método principal que ejecuta todo el algoritmo
    public void ejecutar() {
        System.out.println("=== ALGORITMO DE PLANIFICACIÓN POR PRIORIDAD ===\n");

        // Paso 1: Mostrar procesos originales
        mostrarProcesosOriginales();

        // Paso 2: Ordenar y ejecutar
        ordenarYEjecutar();

        // Paso 3: Calcular tiempos individuales
        calcularTiempos();

        // Paso 4: Mostrar resultados detallados
        mostrarResultadosDetallados();

        // Paso 5: Calcular y mostrar promedios
        calcularPromedios();
    }

    private void mostrarProcesosOriginales() {
        System.out.println("PROCESOS INGRESADOS:");
        System.out.println("Proceso | Ráfaga CPU | Tiempo Llegada | Prioridad");
        System.out.println("--------|------------|----------------|----------");
        for (Proceso p : procesos) {
            System.out.printf("   %s    |     %d      |       %d        |     %d\n",
                    p.getNombre(), p.getRafagaCPU(), p.getTiempoLlegada(), p.getPrioridad());
        }
        System.out.println();
    }

    private void ordenarYEjecutar() {
        List<Proceso> procesosRestantes = new ArrayList<>(procesos);
        int tiempoActual = 0;

        System.out.println("ORDEN DE EJECUCIÓN (simulación):");
        System.out.println("------------------------------------------------");

        while (!procesosRestantes.isEmpty()) {
            // Buscar procesos que ya llegaron
            List<Proceso> procesosDisponibles = new ArrayList<>();
            for (Proceso p : procesosRestantes) {
                if (p.getTiempoLlegada() <= tiempoActual) {
                    procesosDisponibles.add(p);
                }
            }

            // Si no hay procesos disponibles, avanzar el tiempo
            if (procesosDisponibles.isEmpty()) {
                tiempoActual++;
                continue;
            }

            // Ordenar por prioridad (menor = mayor prioridad), luego por tiempo de llegada
            Proceso procesoSeleccionado = procesosDisponibles.get(0);
            for (Proceso p : procesosDisponibles) {
                if (p.getPrioridad() < procesoSeleccionado.getPrioridad()) {
                    procesoSeleccionado = p;
                } else if (p.getPrioridad() == procesoSeleccionado.getPrioridad()) {
                    // Empate en prioridad, verificar tiempo de llegada
                    if (p.getTiempoLlegada() < procesoSeleccionado.getTiempoLlegada()) {
                        procesoSeleccionado = p;
                    }
                }
            }

            // Ejecutar el proceso seleccionado
            procesoSeleccionado.setTiempoInicio(tiempoActual);
            tiempoActual += procesoSeleccionado.getRafagaCPU();
            procesoSeleccionado.setTiempoFin(tiempoActual);

            System.out.printf("Proceso %s ejecutado de t=%d a t=%d (Prioridad=%d, Llegada=%d)\n",
                    procesoSeleccionado.getNombre(),
                    procesoSeleccionado.getTiempoInicio(),
                    procesoSeleccionado.getTiempoFin(),
                    procesoSeleccionado.getPrioridad(),
                    procesoSeleccionado.getTiempoLlegada());

            procesosOrdenados.add(procesoSeleccionado);
            procesosRestantes.remove(procesoSeleccionado);
        }
        System.out.println();
    }

    private void calcularTiempos() {
        System.out.println("CÁLCULO DE TIEMPOS INDIVIDUALES:");
        System.out.println("------------------------------------------------");

        for (Proceso p : procesosOrdenados) {
            // Tiempo de Espera = Tiempo de Inicio - Tiempo de Llegada
            int tiempoEspera = p.getTiempoInicio() - p.getTiempoLlegada();
            p.setTiempoEspera(tiempoEspera);

            System.out.printf("Proceso %s: TME = (%d - %d) = %d ut\n",
                    p.getNombre(),
                    p.getTiempoInicio(),
                    p.getTiempoLlegada(),
                    tiempoEspera);
        }

        System.out.println();

        for (Proceso p : procesosOrdenados) {
            // Tiempo de Retorno = Tiempo de Fin (simplemente cuando termina)
            int tiempoRetorno = p.getTiempoFin();
            p.setTiempoRetorno(tiempoRetorno);

            System.out.printf("Proceso %s: TMR = %d\n",
                    p.getNombre(),
                    tiempoRetorno);
        }
        System.out.println();
    }

    private void mostrarResultadosDetallados() {
        System.out.println("RESULTADOS DETALLADOS:");
        System.out.println("Proceso | Inicio | Fin | TME | TMR");
        System.out.println("--------|--------|-----|-----|----");
        for (Proceso p : procesosOrdenados) {
            System.out.printf("   %s    |   %d    | %d   | %d   | %d\n",
                    p.getNombre(),
                    p.getTiempoInicio(),
                    p.getTiempoFin(),
                    p.getTiempoEspera(),
                    p.getTiempoRetorno());
        }
        System.out.println();
    }

    private void calcularPromedios() {
        int sumaTME = 0;
        int sumaTMR = 0;

        System.out.println("CÁLCULO DE PROMEDIOS:");
        System.out.println("------------------------------------------------");

        // Mostrar suma de TME
        System.out.print("TME = (");
        for (int i = 0; i < procesosOrdenados.size(); i++) {
            System.out.print(procesosOrdenados.get(i).getTiempoEspera());
            sumaTME += procesosOrdenados.get(i).getTiempoEspera();
            if (i < procesosOrdenados.size() - 1) {
                System.out.print(" + ");
            }
        }
        double promedioTME = (double) sumaTME / procesosOrdenados.size();
        System.out.printf(") / %d = %.2f ut\n", procesosOrdenados.size(), promedioTME);

        // Mostrar suma de TMR
        System.out.print("TMR = (");
        for (int i = 0; i < procesosOrdenados.size(); i++) {
            System.out.print(procesosOrdenados.get(i).getTiempoRetorno());
            sumaTMR += procesosOrdenados.get(i).getTiempoRetorno();
            if (i < procesosOrdenados.size() - 1) {
                System.out.print(" + ");
            }
        }
        double promedioTMR = (double) sumaTMR / procesosOrdenados.size();
        System.out.printf(") / %d = %.2f ut\n", procesosOrdenados.size(), promedioTMR);

        System.out.println("\n=== RESULTADOS FINALES ===");
        System.out.printf("TME Promedio: %.2f ut\n", promedioTME);
        System.out.printf("TMR Promedio: %.2f ut\n", promedioTMR);
    }
}
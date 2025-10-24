package org.example;

public class Proceso {

        private String nombre;
        private int rafagaCPU;
        private int tiempoLlegada;
        private int prioridad;

        // Variables calculadas durante la ejecución
        private int tiempoInicio;
        private int tiempoFin;
        private int tiempoEspera;
        private int tiempoRetorno;

        // Constructor
        public Proceso(String nombre, int rafagaCPU, int tiempoLlegada, int prioridad) {
            this.nombre = nombre;
            this.rafagaCPU = rafagaCPU;
            this.tiempoLlegada = tiempoLlegada;
            this.prioridad = prioridad;
            this.tiempoInicio = 0;
            this.tiempoFin = 0;
            this.tiempoEspera = 0;
            this.tiempoRetorno = 0;
        }

        // Getters
        public String getNombre() {
            return nombre;
        }

        public int getRafagaCPU() {
            return rafagaCPU;
        }

        public int getTiempoLlegada() {
            return tiempoLlegada;
        }

        public int getPrioridad() {
            return prioridad;
        }

        public int getTiempoInicio() {
            return tiempoInicio;
        }

        public int getTiempoFin() {
            return tiempoFin;
        }

        public int getTiempoEspera() {
            return tiempoEspera;
        }

        public int getTiempoRetorno() {
            return tiempoRetorno;
        }

        // Setters
        public void setTiempoInicio(int tiempoInicio) {
            this.tiempoInicio = tiempoInicio;
        }

        public void setTiempoFin(int tiempoFin) {
            this.tiempoFin = tiempoFin;
        }

        public void setTiempoEspera(int tiempoEspera) {
            this.tiempoEspera = tiempoEspera;
        }

        public void setTiempoRetorno(int tiempoRetorno) {
            this.tiempoRetorno = tiempoRetorno;
        }

        @Override
        public String toString() {
            return "Proceso " + nombre +
                    " [Ráfaga=" + rafagaCPU +
                    ", Llegada=" + tiempoLlegada +
                    ", Prioridad=" + prioridad + "]";
        }
    }


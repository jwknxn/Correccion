/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Justin
 */
public class Ejercicio1 {
    public static abstract class Personal {
        protected int cantidadHijos;
        protected int hijosMenoresEdad;

        public Personal(int cantidadHijos, int hijosMenoresEdad) {
            this.cantidadHijos = cantidadHijos;
            this.hijosMenoresEdad = hijosMenoresEdad;
        }

        // Método común para calcular la bonificación por hijos
        protected double calcularBonoHijos() {
            return (cantidadHijos * 20.0) + (hijosMenoresEdad * 15.0);
        }

        public abstract double calcularSueldoFinal();
    }

    public static class Administrativo extends Personal {
        private double sueldoBase = 850.0;
        private String jornada; // "matutina" o "vespertina"

        public Administrativo(int cantidadHijos, int hijosMenoresEdad, String jornada) {
            super(cantidadHijos, hijosMenoresEdad);
            this.jornada = jornada.toLowerCase();
        }

        @Override
        public double calcularSueldoFinal() {
            double bonoJornada = 0;
            if (jornada.equals("vespertina") || jornada.equals("matutina")) {
                bonoJornada = 3.50;
            }
            return sueldoBase + bonoJornada + calcularBonoHijos();
        }
    }

    // SUB CLASE 2
    public static class Operativo extends Personal {
        private double sueldoBase = 920.0;
        private String estado; // "campo" o "papeleo"

        public Operativo(int cantidadHijos, int hijosMenoresEdad, String estado) {
            super(cantidadHijos, hijosMenoresEdad);
            this.estado = estado.toLowerCase();
        }

        @Override
        public double calcularSueldoFinal() {
            double bonoEstado = 0;
            if (estado.equals("campo")) {
                bonoEstado = 10.0;
            } else if (estado.equals("papeleo")) {
                bonoEstado = 5.0;
            }
            return sueldoBase + bonoEstado + calcularBonoHijos();
        }
    }

    public static void main(String[] args) {
        // Validación Administrativo: 2 hijos, 1 menor de edad, jornada vespertina
        Personal admin = new Administrativo(2, 1, "vespertina");
        System.out.println("Sueldo Administrativo: $" + admin.calcularSueldoFinal()); 
        // 850 + 3.50 + (2*20) + (1*15) = 908.5

        // Validación Operativo: 3 hijos, 2 menores de edad, en campo
        Personal oper = new Operativo(3, 2, "campo");
        System.out.println("Sueldo Operativo: $" + oper.calcularSueldoFinal());
        // 920 + 10 + (3*20) + (2*15) = 1020.0
    }
}

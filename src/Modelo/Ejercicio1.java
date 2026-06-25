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

        protected double calcularBonoHijos() {
            return (cantidadHijos * 20.00) + (hijosMenoresEdad * 15.00);
        }

        public abstract double calcularSueldoFinal();
    }

    public static class Administrativo extends Personal {
        private double sueldoBase = 850.00;
        private String jornada; 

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

    public static class Operativo extends Personal {
        private double sueldoBase = 920.00;
        private String estado;

        public Operativo(int cantidadHijos, int hijosMenoresEdad, String estado) {
            super(cantidadHijos, hijosMenoresEdad);
            this.estado = estado.toLowerCase();
        }

        @Override
        public double calcularSueldoFinal() {
            double bonoEstado = 0;
            if (estado.equals("campo")) {
                bonoEstado = 10.00;
            } else if (estado.equals("papeleo")) {
                bonoEstado = 5.00;
            }
            return sueldoBase + bonoEstado + calcularBonoHijos();
        }
    }

    public static void main(String[] args) {
        Personal admin = new Administrativo(2, 1, "vespertina");
        System.out.println("Sueldo Administrativo: $" + admin.calcularSueldoFinal()); 
        
        Personal oper = new Operativo(3, 2, "campo");
        System.out.println("Sueldo Operativo: $" + oper.calcularSueldoFinal());
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Justin
 */
import java.util.ArrayList;
import java.util.List;

public class Ejercicio2 {
    static class Persona {}
    static class Empleado extends Persona {}

    static class Vehiculo {}
    static class Carro extends Vehiculo {}

    public static void main(String[] args) {
        
        List<Persona> listaPersona = new ArrayList<>();
        listaPersona.add(new Empleado()); 
        System.out.println("Objeto Empleado agregado a listaPersona");

        List<Carro> listaCarro = new ArrayList<>();
    }
}

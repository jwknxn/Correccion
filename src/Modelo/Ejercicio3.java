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
import java.util.Arrays;
import java.util.List;

public class Ejercicio3 {
    public static void main(String[] args) {
        
        List<List<String>> listaDeListas = new ArrayList<>();

        List<String> subLista1 = new ArrayList<>(Arrays.asList("A1", "A2", "A3"));
        List<String> subLista2 = new ArrayList<>(Arrays.asList("B1", "B2"));
        List<String> subLista3 = new ArrayList<>(Arrays.asList("C1", "C2", "C3", "C4"));

        listaDeListas.add(subLista1);
        listaDeListas.add(subLista2);
        listaDeListas.add(subLista3);

        System.out.println("Lista de Listas completa: " + listaDeListas);
        
        System.out.println("Elemento en [1][1]z: " + listaDeListas.get(1).get(1));
    }
}

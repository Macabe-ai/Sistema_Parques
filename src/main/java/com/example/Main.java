package com.example;
import java.util.ArrayList;

import com.example.JardinBotanico;
import com.example.EspacioCultural;
import com.example.MuseoDeAntioquia;
import com.example.ParqueExplora;


public class Main {

    public static void main(String[] args) {

        ArrayList<EspacioCultural> espacios = new ArrayList<>();

        // Agregar instancias
        espacios.add(new JardinBotanico());
        espacios.add(new MuseoDeAntioquia());
        espacios.add(new ParqueExplora());

        // Recorrer con for-each
        for (EspacioCultural lugar : espacios) {

            System.out.println("Lugar: " + lugar.getClass().getSimpleName());

            lugar.mostrarHorario();

            System.out.println("Requisito: " + lugar.obtenerRequisitoEntrada());

            lugar.realizarActividadPrincipal();

            System.out.println("-----------------------------------");
        }
    }
}
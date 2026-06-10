package model;

import java.util.ArrayList;
import java.util.List;

public class Funcion {

    private Pelicula pelicula;
    private String horario;
    private int capacidadSala;

    private int asientosDisponibles;
    private int entradasVendidas;

    private List<Integer> asientosOcupados;

    public Funcion(Pelicula pelicula, String horario, int capacidadSala) {

        this.pelicula = pelicula;
        this.horario = horario;
        this.capacidadSala = capacidadSala;

        this.asientosDisponibles = capacidadSala;
        this.entradasVendidas = 0;

        this.asientosOcupados = new ArrayList<>();
    }

    public Pelicula getPelicula() {
        return pelicula;
    }

    public String getHorario() {
        return horario;
    }

    public int getCapacidadSala() {
        return capacidadSala;
    }

    public int getAsientosDisponibles() {
        return asientosDisponibles;
    }

    public int getEntradasVendidas() {
        return entradasVendidas;
    }

    public boolean venderEntrada(int asiento) {

        if (asientosDisponibles <= 0) {
            return false;
        }

        if (asientosOcupados.contains(asiento)) {
            return false;
        }

        asientosOcupados.add(asiento);

        entradasVendidas++;
        asientosDisponibles--;

        return true;
    }

    public void mostrarInfo() {

        System.out.println("Película: " + pelicula.getTitulo());
        System.out.println("Horario: " + horario);
        System.out.println("Capacidad: " + capacidadSala);
        System.out.println("Entradas vendidas: " + entradasVendidas);
        System.out.println("Asientos disponibles: " + asientosDisponibles);
    }
}
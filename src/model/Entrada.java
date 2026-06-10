package model;

public class Entrada {

    private Cliente cliente;
    private Funcion funcion;
    private int numeroAsiento;

    public Entrada(Cliente cliente, Funcion funcion, int numeroAsiento) {

        this.cliente = cliente;
        this.funcion = funcion;
        this.numeroAsiento = numeroAsiento;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Funcion getFuncion() {
        return funcion;
    }

    public int getNumeroAsiento() {
        return numeroAsiento;
    }

    public void mostrarResumen() {

        System.out.println("\n===== ENTRADA =====");
        System.out.println("Cliente: " + cliente.getNombre());
        System.out.println("Película: " + funcion.getPelicula().getTitulo());
        System.out.println("Horario: " + funcion.getHorario());
        System.out.println("Asiento: " + numeroAsiento);
        System.out.println("===================\n");
    }
}
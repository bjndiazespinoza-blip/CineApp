package service;

import model.*;
import util.ValidacionUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CineService {

    private List<Cliente> clientes;
    private List<Funcion> funciones;

    private Scanner scanner;

    public CineService() {

        clientes = new ArrayList<>();
        funciones = new ArrayList<>();
        scanner = new Scanner(System.in);

        cargarFunciones();
    }

    public void iniciar() {

        int opcion;

        do {

            System.out.println("\n===== SISTEMA DE CINE =====");
            System.out.println("1) Crear cliente");
            System.out.println("2) Ver cartelera");
            System.out.println("3) Comprar entrada");
            System.out.println("4) Ver entradas del cliente");
            System.out.println("0) Salir");
            System.out.print("Seleccione una opción: ");

            opcion = ValidacionUtil.leerEntero(scanner);

            switch (opcion) {

                case 1:
                    crearCliente();
                    break;

                case 2:
                    verCartelera();
                    break;

                case 3:
                    comprarEntrada();
                    break;

                case 4:
                    verEntradasCliente();
                    break;

                case 0:
                    System.out.println("Hasta luego.");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);
    }

    private void crearCliente() {

        System.out.print("Nombre del cliente: ");
        String nombre = scanner.nextLine();

        clientes.add(new Cliente(nombre));

        System.out.println("Cliente creado correctamente.");
    }

    private void verCartelera() {

        for (int i = 0; i < funciones.size(); i++) {

            System.out.println("\nID: " + i);
            funciones.get(i).mostrarInfo();
        }
    }

    private void comprarEntrada() {

        if (clientes.isEmpty()) {
            System.out.println("Debe crear un cliente primero.");
            return;
        }

        verCartelera();

        System.out.print("Seleccione función: ");
        int idFuncion = ValidacionUtil.leerEntero(scanner);

        if (idFuncion < 0 || idFuncion >= funciones.size()) {
            System.out.println("Función inválida.");
            return;
        }

        System.out.println("\nClientes:");

        for (int i = 0; i < clientes.size(); i++) {
            System.out.println(i + " - " + clientes.get(i).getNombre());
        }

        System.out.print("Seleccione cliente: ");
        int idCliente = ValidacionUtil.leerEntero(scanner);

        if (idCliente < 0 || idCliente >= clientes.size()) {
            System.out.println("Cliente inválido.");
            return;
        }

        System.out.print("Número de asiento: ");
        int asiento = ValidacionUtil.leerEntero(scanner);

        Funcion funcion = funciones.get(idFuncion);

        if (!funcion.venderEntrada(asiento)) {
            System.out.println("Asiento ocupado o sala llena.");
            return;
        }

        Cliente cliente = clientes.get(idCliente);

        Entrada entrada = new Entrada(cliente, funcion, asiento);

        cliente.agregarEntrada(entrada);

        System.out.println("Entrada comprada correctamente.");
        entrada.mostrarResumen();
    }

    private void verEntradasCliente() {

        if (clientes.isEmpty()) {
            System.out.println("No existen clientes.");
            return;
        }

        for (int i = 0; i < clientes.size(); i++) {
            System.out.println(i + " - " + clientes.get(i).getNombre());
        }

        System.out.print("Seleccione cliente: ");
        int id = ValidacionUtil.leerEntero(scanner);

        if (id < 0 || id >= clientes.size()) {
            System.out.println("Cliente inválido.");
            return;
        }

        Cliente cliente = clientes.get(id);

        if (cliente.getEntradas().isEmpty()) {
            System.out.println("No tiene entradas compradas.");
            return;
        }

        for (Entrada entrada : cliente.getEntradas()) {
            entrada.mostrarResumen();
        }
    }

    private void cargarFunciones() {

        Pelicula p1 = new Pelicula("Interstellar", 169);
        Pelicula p2 = new Pelicula("Spider-Man", 120);
        Pelicula p3 = new Pelicula("Toy Story", 90);

        funciones.add(new Funcion(p1, "18:00", 10));
        funciones.add(new Funcion(p2, "20:00", 8));
        funciones.add(new Funcion(p3, "16:00", 12));
    }
}
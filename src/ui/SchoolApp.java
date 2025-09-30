package ui;

import java.util.Scanner;
import model.SchoolController;

public class SchoolApp {


    private SchoolController computaricemos;
    private Scanner input;

    // Constructor
    public SchoolApp() {
        input = new Scanner(System.in);
        //falta completar el constructor
    }

    public static void main(String[] args) {

        SchoolApp ui = new SchoolApp();
        ui.menu();

    }



    public void menu() {

        System.out.println("Bienvenido a Computaricemos");

        int option = 0;
        do {
            System.out.println("\nMenu Principal");
            System.out.println("--------------------------------------------------------");
            System.out.println("Digite alguna de las siguientes opciones");
            System.out.println("1) Registrar computador");
            System.out.println("2) Registrar incidente en computador");
            System.out.println("3) Resolver un incidente");
            System.out.println("9) Salir del sistema");
            option = input.nextInt();

            switch (option) {
                case 1:
                    registrarComputador();
                    break;
                case 2:
                    registrarIncidenteEnComputador();
                    break;
                case 3:
                    resolverIncidente();
                    break;
                case 9:
                    System.out.println("\nGracias por usar nuestros servicios. Adios!");
                    break;
                default:
                    System.out.println("\nOpcion invalida. Intente nuevamente.");
                    break;
            }

        } while (option != 0);

    }

    /*
     * ATENCION !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
     * Los siguientes metodos estan incompletos.
     * Agregue la logica necesaria (instrucciones) para satisfacer los
     * requerimientos
     */

    public void registrarComputador() {

    }

    public void registrarIncidenteEnComputador() {

    }

    public void resolverIncidente() {

    }

}
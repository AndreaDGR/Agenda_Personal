import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Agenda agenda = new Agenda();
        Scanner entrada = new Scanner(System.in);
        int opcion;

        do { 
            System.out.println("\n--- AGENDA DE CONTACTOS ---");
            System.out.println("1. Agregar contacto");
            System.out.println("2. Listar contactos");
            System.out.println("3. Buscar contacto");
            System.out.println("4. Guardar contactos");
            System.out.println("5. Cargar contactos");
            System.out.println("6. Salir");
            System.out.print("Elige una opción: ");
            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {
                case 1:
                    String nombre = Validador.pedirNombreValido(entrada);
                    String telefono = Validador.pedirTelefonoValido(entrada);
                    String email = Validador.pedirEmailValido(entrada);
                    agenda.agregarContacto(new Contacto(nombre, telefono, email));
                    break;

                case 2:
                    agenda.listarContactos();
                    break;

                case 3:
                    System.out.println("Introduce un nombre: ");
                    String nombreBuscar = entrada.nextLine();
                    Contacto encontrado = agenda.buscarContacto(nombreBuscar);

                    if (encontrado != null) {
                        System.out.println("Contacto encontrado: " + encontrado);
                    } else {
                        System.out.println("No se ha encontrado ningún contacto con ese nombre.");
                    }
                    break;

                case 4:
                    agenda.guardarEnArchivo("contactos.txt");
                    break;

                case 5:
                    agenda.cargarDesdeArchivo("contactos.txt");
                    break;
                
                case 6:
                    System.out.println("Saliendo de la agenda...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 6);

        entrada.close();
        
    }
}
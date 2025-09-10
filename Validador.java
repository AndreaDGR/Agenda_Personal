import java.util.Scanner;

public class Validador {


    //Métodos de validación
    public static String pedirNombreValido(Scanner entrada) {
        String nombre;

        do {
            System.out.print("Nombre: ");
            nombre = entrada.nextLine();

            if (nombre.isEmpty()) {
                System.out.println("El nombre no puede estar vacío. Introduce un nombre.");
            }
        } while (nombre.isEmpty());
        return nombre;
    }
    
    public static String pedirTelefonoValido(Scanner entrada) {
            String telefono;

            do { 
                System.out.print("Teléfono: ");
                telefono =  entrada.nextLine();

                if (!telefono.matches("^\\+?[0-9]+$")) {
                    System.out.println("Teléfono no válido. Debe contener solo números y opcionalmente un + al inicio. Vuelve a introducir un teléfono válido.");
                }
            } while (!telefono.matches("^\\+?[0-9]+$"));
            return telefono;
        }

    public static String pedirEmailValido(Scanner entrada) {
        String email;

        do { 
            System.out.print("Email: ");
            email = entrada.nextLine();

            if (!email.matches("^[\\w._%+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
                System.out.println("Email no válido. Debe tener un formato usuario@dominio.com. Vuelve a intentarlo.");
            }
        } while (!email.matches("^[\\w._%+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"));
        return email;

    }


    
}

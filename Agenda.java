import java.io.*;
import java.util.ArrayList;

public class Agenda {

    //Atributos
    private ArrayList<Contacto> contactos;

    //Constructor
    public Agenda() {
        contactos = new ArrayList<>();
    }

    //Métodos
    public void agregarContacto(Contacto c) {
        contactos.add(c);
        System.out.println("Contacto agregado correctamente.");
    }

    public void listarContactos() {
        if (contactos.isEmpty()) {
            System.out.println("No hay contactos en la agenda.");
        } else {
            for (Contacto c : contactos) {
                System.out.println(c);
            }
        }
    }

    public Contacto buscarContacto(String nombre) {
        for (Contacto c : contactos) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                return c;
            }
        }
        return null;
    }


    //Método para guardar contactos en un archivo
    public void guardarEnArchivo(String nombreArchivo) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(nombreArchivo))) {
            for (Contacto c : contactos) {
                pw.println(c.getNombre() + ";" + c.getTelefono() + ";" + c.getEmail());
            }
            System.out.println("Contacto(s) guardado(s) en el archivo: " + nombreArchivo);
        } catch (IOException e) {
            System.out.println("Error al guardar contacto(s): " + e.getMessage());
        }

    }


    //Método para cargar contactos desde un archivo
    public void cargarDesdeArchivo(String nombreArchivo) {
        contactos.clear(); //limpia la lista antes de cargar el archivo

        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(";");

                if (partes.length == 3) {
                    contactos.add(new Contacto(partes[0], partes[1], partes[2]));
                }
            }

            System.out.println("Contactos cargados desde el archivo: " + nombreArchivo);

        } catch (IOException e) {
            System.out.println("Error al cargar el archivo: " + e.getMessage());
        }
    }
    
}

public class Contacto {

    //Atributos
    private String nombre;
    private String telefono;
    private String email;

    //Constructor
    public Contacto (String nombre, String telefono, String email) {
        this.nombre = nombre;
        setTelefono(telefono);
        this.email = email;
    }

    //Getter

    public String getNombre(){
        return this.nombre;
    }

    public String getTelefono() {
        return this.telefono;
    }

    public String getEmail() {
        return this.email;
    }


    //Setter

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTelefono(String telefono) {
        if (telefono.matches("^\\+?[0-9]+$")) {
            this.telefono = telefono;
        } else {
            System.out.println("Teléfono no válido. Debe contener solo números y opcionalmente un + al inicio.");
        }   
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Nombre: " + this.nombre + ", Teléfono: " + telefono + ", Email: " + this.email;
    }
    
}

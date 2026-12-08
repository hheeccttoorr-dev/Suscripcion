// Clase abstracta Suscripcion
public abstract class Suscripcion {
    // Atributo protected: las clases hijas pueden usarlo
    protected String nombreUsuario;

    // Constructor: guarda el nombre del usuario
    public Suscripcion(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    // Método abstracto: no tiene cuerpo, cada clase hija está obligada a escribirlo
    public abstract double calcularCuotaMensual();

    // Método concreto: ya está hecho y las clases hijas lo heredan tal cual
    public void mostrarUsuario() {
        System.out.println("Usuario: " + nombreUsuario);
    }
}

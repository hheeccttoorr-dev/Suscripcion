public abstract class Suscripcion {
    protected String nombreUsuario;

    public Suscripcion(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public abstract double calcularCuotaMensual();

    public void mostrarUsuario() {
        System.out.println("Usuario: " + nombreUsuario);
    }
}
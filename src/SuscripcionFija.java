// Suscripción de cuota fija: se paga siempre lo mismo cada mes
public class SuscripcionFija extends Suscripcion {
    // Atributo propio: la cuota mensual
    private double cuotaMensual;

    // Constructor: super(...) guarda el usuario en la clase padre y después se guarda la cuota
    public SuscripcionFija(String nombreUsuario, double cuotaMensual) {
        super(nombreUsuario);
        this.cuotaMensual = cuotaMensual;
    }

    // Devuelve la cuota fija
    @Override
    public double calcularCuotaMensual() {
        return cuotaMensual;
    }
}

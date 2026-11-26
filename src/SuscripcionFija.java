public class SuscripcionFija extends Suscripcion {
    private double cuotaMensual;

    public SuscripcionFija(String nombreUsuario, double cuotaMensual) {
        super(nombreUsuario);
        this.cuotaMensual = cuotaMensual;
    }

    @Override
    public double calcularCuotaMensual() {
        return cuotaMensual;
    }
}

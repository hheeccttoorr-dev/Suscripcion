public class SuscripcionPorUso extends Suscripcion {
    private int gigasConsumidos;
    private double precioPorGiga;

    public SuscripcionPorUso(String nombreUsuario, int gigasConsumidos, double precioPorGiga) {
        super(nombreUsuario);
        this.gigasConsumidos = gigasConsumidos;
        this.precioPorGiga = precioPorGiga;
    }

    @Override
    public double calcularCuotaMensual() {
        return gigasConsumidos * precioPorGiga;
    }
}

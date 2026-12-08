// Suscripción por uso: se paga según los gigas consumidos
public class SuscripcionPorUso extends Suscripcion {
    // Atributos propios: gigas consumidos y precio de cada giga
    private int gigasConsumidos;
    private double precioPorGiga;

    // Constructor: super(...) guarda el usuario en la clase padre y después se guardan los otros dos datos
    public SuscripcionPorUso(String nombreUsuario, int gigasConsumidos, double precioPorGiga) {
        super(nombreUsuario);
        this.gigasConsumidos = gigasConsumidos;
        this.precioPorGiga = precioPorGiga;
    }

    // La cuota es el producto de los gigas consumidos por el precio por giga
    @Override
    public double calcularCuotaMensual() {
        return gigasConsumidos * precioPorGiga;
    }
}

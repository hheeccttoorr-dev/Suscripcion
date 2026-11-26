public class Main {
    static void main(){
        Suscripcion[] suscripcion = {
                new SuscripcionFija("Manolin", 520.12),
                new SuscripcionPorUso("Luis", 50, 10.15),
        };

        double totalCuotas = 0;
        for (Suscripcion s : suscripcion) {
            s.mostrarUsuario();
            double cuota = s.calcularCuotaMensual();
            totalCuotas += cuota;
            System.out.println("Cuota: " + s.calcularCuotaMensual());
        }
        System.out.println("Suma: " + totalCuotas);
    }
}

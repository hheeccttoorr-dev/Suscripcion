// Clase de prueba
public class Main {
    // Método main: aquí empieza el programa. Está escrito sin String[] args,
    // algo que solo admiten las versiones recientes de Java (a partir de la 25).
    static void main(){
        // Array de tipo Suscripcion con una suscripción fija y otra por uso
        // (polimorfismo: cada una calcula su cuota a su manera)
        Suscripcion[] suscripcion = {
                new SuscripcionFija("Manolin", 515.12),
                new SuscripcionPorUso("Luis", 50, 10.15),
        };

        // Aquí iremos sumando todas las cuotas
        double totalCuotas = 0;
        // Recorremos el array: mostramos cada usuario y su cuota, y la sumamos al total
        for (Suscripcion s : suscripcion) {
            s.mostrarUsuario();
            // Calculamos la cuota de esta suscripción y la sumamos al total
            double cuota = s.calcularCuotaMensual();
            totalCuotas += cuota;
            // Mostramos la cuota (vuelve a llamar a calcularCuotaMensual())
            System.out.println("Cuota: " + s.calcularCuotaMensual());
        }
        // Al terminar el bucle mostramos la suma de todas las cuotas
        System.out.println("Suma: " + totalCuotas);

        /*
         Si se escribe aquí: new Suscripcion("x");
         el compilador da el error:
         Suscripcion is abstract; cannot be instantiated
         Una clase abstracta no se puede instanciar: solo se pueden crear objetos
         de sus clases hijas (SuscripcionFija, SuscripcionPorUso). Por eso se borra la línea.
         */
    }
}

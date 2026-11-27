package con_srp;

public class Main {
    public static void main(String[] args) {
        // BIEN: Cada objeto cumple un rol claro y específico.
        Factura factura = new Factura("Carlos Pérez", 100000);         // Solo modelo y cálculo.
        FacturaRepository repository = new FacturaRepository();        // Solo almacenamiento.
        FacturaNotificador notificador = new FacturaNotificador();     // Solo envío de mensajes.

        System.out.println("=== EJECUCIÓN CON SRP ===");

        // BIEN: El código es más legible, modular y fácil de mantener.
        // Si falla el envío de correo, sabes exactamente que el problema está en FacturaNotificador
        // y puedes corregirlo sin tocar ni arriesgar Factura ni FacturaRepository.
        System.out.println("Total calculado: $" + factura.calcularTotal());
        repository.guardar(factura);
        notificador.enviarPorCorreo(factura, "carlos@ejemplo.com");
    }
}

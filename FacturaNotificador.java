package con_srp;

// BIEN: Clase dedicada EXCLUSIVAMENTE a enviar notificaciones al cliente.
// Su única razón de cambio es si cambia el formato del mensaje o el medio de envío (email, SMS, WhatsApp).
public class FacturaNotificador {

    // BIEN: Recibe la factura y el correo, sin tocar la lógica de negocio ni la base de datos.
    public void enviarPorCorreo(Factura factura, String email) {
        System.out.println("Enviando correo a " + email + "..."); // BIEN: La lógica de envío vive aislada aquí.
        System.out.println("Asunto: Tu factura está lista. Total: $" + factura.calcularTotal());
    }
}

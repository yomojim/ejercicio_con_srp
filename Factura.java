package con_srp;

// BIEN: Esta clase ahora tiene UNA SOLA responsabilidad: representar los datos
// y la lógica de negocio (cálculos) de una factura.
public class Factura {
    private String cliente;   // BIEN: Solo datos estrictamente ligados a la entidad Factura.
    private double subtotal;  // BIEN: Sin variables de conexión a BD ni servidores de correo.

    public Factura(String cliente, double subtotal) {
        this.cliente = cliente;
        this.subtotal = subtotal;
    }

    // BIEN: Expone los datos necesarios de forma controlada para que otras clases los usen.
    public String getCliente() {
        return cliente;
    }

    // BIEN: Única razón de cambio de esta clase -> si cambia la regla fiscal (ej. el porcentaje del IVA).
    // Además, es muy fácil de probar con pruebas unitarias porque no depende de BD ni de internet.
    public double calcularTotal() {
        double iva = 0.19;
        return subtotal + (subtotal * iva);
    }
}

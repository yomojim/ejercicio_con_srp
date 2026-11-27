package con_srp;

// BIEN: Clase dedicada EXCLUSIVAMENTE a la persistencia (guardar/consultar datos).
// Su única razón de cambio es si cambia la base de datos o la forma de almacenamiento.
public class FacturaRepository {

    // BIEN: Recibe la factura ya construida como parámetro (bajo acoplamiento).
    // No calcula impuestos ni envía correos; solo guarda.
    public void guardar(Factura factura) {
        System.out.println("Conectando a la base de datos..."); // BIEN: La lógica de BD vive aislada aquí.
        System.out.println("Factura de " + factura.getCliente() + " guardada por un total de $" + factura.calcularTotal());
    }
}

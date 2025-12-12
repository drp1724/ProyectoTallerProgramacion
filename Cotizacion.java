import java.time.ZonedDateTime;
import java.time.LocalDateTime;
import java.time.ZoneId;
;

public class Cotizacion {

    private int id;
    private java.time.ZonedDateTime fechaHora;

    private double subtotal;
    private double descuento;
    private double igv;
    private double total;

    private Cliente cliente;
    private Vehiculo vehiculo;
    private Vendedor vendedor;

    private static final double IGV_TASA = 0.18;

    public Cotizacion(int id, Cliente cliente, Vehiculo vehiculo, Vendedor vendedor) {
    this.id = id;
    this.cliente = cliente;
    this.vehiculo = vehiculo;
    this.vendedor = vendedor;
    this.fechaHora = java.time.ZonedDateTime.now(java.time.ZoneId.of("America/Lima"));
}


    public void calcularTotal(double descuentoMonto) {
        subtotal = vehiculo.getPrecio();

        if (descuentoMonto < 0) descuentoMonto = 0;
        if (descuentoMonto > subtotal) descuentoMonto = subtotal;

        descuento = descuentoMonto;
        double base = subtotal - descuento;

        igv = base * IGV_TASA;
        total = base + igv;
    }

    public FichaCotizacion generarFicha() {
        return new FichaCotizacion(this);
    }

    public int getId() {
        return id;
    }

    public java.time.ZonedDateTime getFechaHora() {
    return fechaHora;
}


    public double getSubtotal() {
        return subtotal;
    }

    public double getDescuento() {
        return descuento;
    }

    public double getIgv() {
        return igv;
    }

    public double getTotal() {
        return total;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public Vendedor getVendedor() {
        return vendedor;
    }
}
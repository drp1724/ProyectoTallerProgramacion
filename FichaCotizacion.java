import java.time.format.DateTimeFormatter;

public class FichaCotizacion {

    private Cotizacion cotizacion;

    public FichaCotizacion(Cotizacion cotizacion) {
        this.cotizacion = cotizacion;
    }

    public void mostrarFicha() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.println("\n================ LUXOR MOTORS ================");
        System.out.println("              FICHA DE COTIZACIÓN");
        System.out.println("---------------------------------------------");
        System.out.println("N° Cotización: " + cotizacion.getId());
        System.out.println("Fecha/Hora  : " + cotizacion.getFechaHora().format(formato));

        System.out.println("\n[Vendedor]");
        System.out.println("Código : " + cotizacion.getVendedor().getCodigo());
        System.out.println("Nombre : " + cotizacion.getVendedor().getNombre());

        System.out.println("\n[Cliente]");
        System.out.println("Nombre   : " + cotizacion.getCliente().getNombre());
        System.out.println("DNI      : " + cotizacion.getCliente().getDni());
        System.out.println("Teléfono : " + cotizacion.getCliente().getTelefono());
        System.out.println("Correo   : " + cotizacion.getCliente().getCorreo());

        System.out.println("\n[Vehículo]");
        System.out.println("Modelo : " + cotizacion.getVehiculo().getMarca() + " "
                + cotizacion.getVehiculo().getModelo());
        System.out.println("Año    : " + cotizacion.getVehiculo().getAnio());

        System.out.println("\n[Resumen]");
        System.out.println("Subtotal  : S/ " + String.format("%.2f", cotizacion.getSubtotal()));
        System.out.println("Descuento : S/ " + String.format("%.2f", cotizacion.getDescuento()));
        System.out.println("IGV (18%) : S/ " + String.format("%.2f", cotizacion.getIgv()));
        System.out.println("TOTAL     : S/ " + String.format("%.2f", cotizacion.getTotal()));

        System.out.println("=============================================\n");
    }
}
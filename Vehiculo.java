public class Vehiculo {

    private String marca;
    private String modelo;
    private int anio;
    private double precio;
    private boolean disponible;

    public Vehiculo(String marca, String modelo, int anio, double precio, boolean disponible) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.precio = precio;
        this.disponible = disponible;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAnio() {
        return anio;
    }

    public double getPrecio() {
        return precio;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public String resumen() {
        return marca + " " + modelo + " (" + anio + ") - S/ "
                + String.format("%.2f", precio)
                + " - " + (disponible ? "Disponible" : "No disponible");
    }
}
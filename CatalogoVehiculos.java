import java.util.ArrayList;

public class CatalogoVehiculos {

    private ArrayList<Vehiculo> listaVehiculos;

    public CatalogoVehiculos() {
        listaVehiculos = new ArrayList<>();
    }

    public void agregarVehiculo(Vehiculo v) {
        listaVehiculos.add(v);
    }

    public void listarVehiculosDisponibles() {
        boolean hay = false;

        for (int i = 0; i < listaVehiculos.size(); i++) {
            Vehiculo v = listaVehiculos.get(i);
            if (v.isDisponible()) {
                System.out.println(i + ") " + v.resumen());
                hay = true;
            }
        }

        if (!hay) {
            System.out.println("No hay vehículos disponibles.");
        }
    }

    public Vehiculo obtenerVehiculo(int indice) {
        if (indice < 0 || indice >= listaVehiculos.size()) {
            return null;
        }
        return listaVehiculos.get(indice);
    }

    public boolean hayDisponibles() {
        for (Vehiculo v : listaVehiculos) {
            if (v.isDisponible()) {
                return true;
            }
        }
        return false;
    }
}
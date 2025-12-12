import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CatalogoVehiculos catalogo = new CatalogoVehiculos();
        catalogo.agregarVehiculo(new Vehiculo("Kia", "Rio", 2022, 52000, true));
        catalogo.agregarVehiculo(new Vehiculo("Kia", "Seltos", 2023, 89000, true));
        catalogo.agregarVehiculo(new Vehiculo("Kia", "Sportage", 2021, 95000, true));

        ArrayList<Cotizacion> listaCotizaciones = new ArrayList<>();
        int contador = 1;
        boolean continuar = true;

        System.out.println("===== SISTEMA DE COTIZACIÓN - LUXOR MOTORS =====");

        while (continuar) {
            System.out.println("\n1) Generar cotización");
            System.out.println("2) Ver vehículos disponibles");
            System.out.println("3) Ver cotizaciones realizadas");
            System.out.println("0) Salir");
            System.out.print("Opción: ");

            int opcion;
            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Entrada inválida.");
                continue;
            }

            switch (opcion) {

                case 1:
                    if (!catalogo.hayDisponibles()) {
                        System.out.println("No hay vehículos disponibles.");
                        break;
                    }

                    System.out.print("Código del vendedor: ");
                    String codVend = sc.nextLine();
                    System.out.print("Nombre del vendedor: ");
                    String nomVend = sc.nextLine();
                    Vendedor vendedor = new Vendedor(codVend, nomVend);

                    System.out.print("Nombre del cliente: ");
                    String nombre = sc.nextLine();
                    System.out.print("DNI: ");
                    String dni = sc.nextLine();
                    System.out.print("Teléfono: ");
                    String tel = sc.nextLine();
                    System.out.print("Correo: ");
                    String cor = sc.nextLine();
                    Cliente cliente = new Cliente(nombre, dni, tel, cor);

                    System.out.println("\nVehículos disponibles:");
                    catalogo.listarVehiculosDisponibles();
                    System.out.print("Índice del vehículo: ");

                    int idx;
                    try {
                        idx = Integer.parseInt(sc.nextLine());
                    } catch (Exception e) {
                        System.out.println("Índice inválido.");
                        break;
                    }

                    Vehiculo v = catalogo.obtenerVehiculo(idx);
                    if (v == null || !v.isDisponible()) {
                        System.out.println("Vehículo no válido.");
                        break;
                    }

                    System.out.print("Descuento (S/): ");
                    double desc;
                    try {
                        desc = Double.parseDouble(sc.nextLine());
                    } catch (Exception e) {
                        desc = 0;
                    }

                    Cotizacion cot = new Cotizacion(
                            contador++, LocalDateTime.now(),
                            cliente, v, vendedor
                    );

                    cot.calcularTotal(desc);
                    FichaCotizacion ficha = cot.generarFicha();
                    ficha.mostrarFicha();

                    listaCotizaciones.add(cot);
                    break;

                case 2:
                    catalogo.listarVehiculosDisponibles();
                    break;

                case 3:
                    if (listaCotizaciones.isEmpty()) {
                        System.out.println("No hay cotizaciones registradas.");
                    } else {
                        for (Cotizacion c : listaCotizaciones) {
                            c.generarFicha().mostrarFicha();
                        }
                    }
                    break;

                case 0:
                    continuar = false;
                    System.out.println("Cerrando sistema...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
            if (opcion != 0) {
            System.out.print("\n¿Desea realizar otra operación? (S/N): ");
             String respuesta = sc.nextLine();

              if (!respuesta.equalsIgnoreCase("S")) {
               continuar = false;
                System.out.println("Cerrando sistema...");
                }
            }

        }

        sc.close();
    }
}
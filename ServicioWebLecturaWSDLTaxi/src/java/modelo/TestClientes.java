/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class TestClientes {
    
    // Este método main es el motor que hace que la clase se pueda ejecutar
    public static void main(String[] args) {
        
        try {
            // 1. Conexión al Web Service
            sw.ConversionSw_Service service = new sw.ConversionSw_Service();
            sw.ConversionSw port = service.getConversionSwPort();


            String cedulaPropietario = "0107909988";
            String cedulaChofer = "0102233445";
            String placaTaxi = "AAA-1234";
            String tipoJornada = "DIA";

            // Método 1: Ganancia Propietario
            double gananciaProp = port.obtenerGananciaPropietario(cedulaPropietario);
            System.out.println("1. Ganancia Propietario: $" + gananciaProp);

            // Método 2: Ganancia Chofer
            double gananciaChof = port.obtenerGananciaChofer(cedulaChofer);
            System.out.println("2. Ganancia Chofer: $" + gananciaChof);

            // Método 3: Total Carreras por Taxi
            int totalCarreras = port.obtenerTotalCarrerasPorTaxi(placaTaxi);
            System.out.println("3. Total Carreras del Taxi: " + totalCarreras);

            // Método 4: Taxi Más Rentable
            String taxiRentable = port.obtenerTaxiMasRentable(cedulaPropietario);
            System.out.println("4. Taxi más rentable: " + taxiRentable);

            // Método 5: Mejor Chofer
            String mejorChofer = port.obtenerMejorChofer(cedulaPropietario);
            System.out.println("5. Mejor Chofer: " + mejorChofer);

            // Método 6: Ingresos por Jornada
            double ingresosJornada = port.obtenerIngresosPorJornada(placaTaxi, tipoJornada);
            System.out.println("6. Ingresos en la jornada " + tipoJornada + ": $" + ingresosJornada);

            // Método 7: Total Recaudado por Taxi
            double totalRecaudado = port.obtenerTotalRecaudadoTaxi(placaTaxi);
            System.out.println("7. Total Recaudado del Taxi: $" + totalRecaudado);

            } catch (Exception ex) {
            System.out.println("Error al conectar con el servidor: " + ex.getMessage());
            }

    }
}
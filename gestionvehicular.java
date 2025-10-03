/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
public class Principal {
   
    public static void main(String[] args) {
        Vehiculo[] vehiculos = {
            new Coche("Toyota", "Corolla", 2020, 4),
            new Moto("Honda", "CBR", 2022, "Deportiva"),
            new Camion("Volvo", "FM", 2021, 10.5)
        };

        for (Vehiculo vehiculo : vehiculos) {
            vehiculo.arrancar();
            vehiculo.detener();
            System.out.println(vehiculo.getInfo());

            if (vehiculo instanceof Coche) {
                System.out.println(((Coche) vehiculo).getInfo(true));
            }

            System.out.println("Capacidad de transporte: " + ((Transportable) vehiculo).capacidadTransporte());
            System.out.println();
        }
    }
}


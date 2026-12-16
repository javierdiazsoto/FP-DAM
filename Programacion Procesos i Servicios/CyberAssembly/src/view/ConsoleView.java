/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

/**
 *
 * @author Javi
 */

import model.concurrency.CentralSoldadura;
import model.concurrency.CintaTransportadora;
import model.concurrency.SupervisorCentral;

public class ConsoleView {

    public void mostrarEstado(CentralSoldadura central,
            CintaTransportadora cinta,
            SupervisorCentral supervisor) {

        System.out.println("\n========== CYBERASSEMBLY ==========");

        System.out.println("Estaciones ocupadas: "
                + central.getEstacionesOcupadas());

        System.out.println("Baterías en la cinta: "
                + cinta.getCantidadBaterias());

        System.out.println("Alerta de emergencia: "
                + (supervisor.isAlertaActiva() ? "ACTIVA" : "INACTIVA"));

        System.out.println("===================================\n");
    }
}

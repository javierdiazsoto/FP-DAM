/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.concurrency;

/**
 *
 * @author Javi
 */


public class SupervisorCentral {

    private boolean alertaActiva = false;

    public synchronized void comprobarAlerta() throws InterruptedException {

        while (alertaActiva) {
            System.out.println("Robot detenido por sobrecalentamiento...");
            wait();
        }
    }

    public synchronized void activarAlerta() {

        alertaActiva = true;
        System.out.println("¡ALERTA! Sobrecalentamiento detectado.");
    }

    public synchronized void resolverAlerta() {

        alertaActiva = false;
        System.out.println("Alerta resuelta. La fábrica continúa.");
        notifyAll();
    }

    public synchronized boolean isAlertaActiva() {
        return alertaActiva;
    }
}

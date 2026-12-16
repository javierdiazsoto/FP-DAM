/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tasks;

/**
 *
 * @author Javi
 */


import model.concurrency.CentralSoldadura;

public class TecnicManteniment implements Runnable {

    private final CentralSoldadura central;

    public TecnicManteniment(CentralSoldadura central) {
        this.central = central;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Thread.sleep(3000);
                central.repararEstacion();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Técnico de mantenimiento finalizado.");
        }
    }
}

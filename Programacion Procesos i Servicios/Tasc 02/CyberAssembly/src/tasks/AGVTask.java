/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tasks;

/**
 *
 * @author Javi
 */

import model.concurrency.CintaTransportadora;

public class AGVTask implements Runnable {

    private final int id;
    private final CintaTransportadora cinta;

    public AGVTask(int id, CintaTransportadora cinta) {
        this.id = id;
        this.cinta = cinta;
    }

    @Override
    public void run() {

        try {
            for (int i = 1; i <= 5; i++) {

                String bateria = "Bateria-AGV" + id + "-" + i;

                cinta.ponerBateria(bateria);

                Thread.sleep(1000);
            }

            System.out.println("AGV " + id + " ha terminado su trabajo.");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("AGV " + id + " interrumpido.");
        }
    }
}

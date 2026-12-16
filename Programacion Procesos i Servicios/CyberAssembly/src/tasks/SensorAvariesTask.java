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
import java.util.Random;

public class SensorAvariesTask implements Runnable {

    private final CentralSoldadura central;
    private final Random random = new Random();

    public SensorAvariesTask(CentralSoldadura central) {
        this.central = central;
    }

    @Override
    public void run() {

        while (!Thread.currentThread().isInterrupted()) {

            try {
                Thread.sleep(5000);

                int estacion = random.nextInt(central.getNumeroEstaciones());

                central.averiarEstacion(estacion);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

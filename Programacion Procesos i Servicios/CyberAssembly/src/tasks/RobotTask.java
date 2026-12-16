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
import model.concurrency.CintaTransportadora;
import model.concurrency.SupervisorCentral;
import model.concurrency.RegistroCalidad;

public class RobotTask implements Runnable {

    private final int id;
    private final CentralSoldadura central;
    private final CintaTransportadora cinta;
    private final SupervisorCentral supervisor;
    private final RegistroCalidad registro;

    public RobotTask(int id,
            CentralSoldadura central,
            CintaTransportadora cinta,
            SupervisorCentral supervisor,
            RegistroCalidad registro) {

        this.id = id;
        this.central = central;
        this.cinta = cinta;
        this.supervisor = supervisor;
        this.registro = registro;
    }

    @Override
    public void run() {

        try {
            for (int i = 0; i < 3; i++) {

                supervisor.comprobarAlerta();

                String bateria = cinta.recogerBateria();

                System.out.println("Robot " + id
                        + " ha recogido " + bateria);

                int estacion = central.ocuparEstacion();

                try {
                    System.out.println("Robot " + id
                            + " soldando en estación " + estacion);

                    Thread.sleep(2000);

                    System.out.println("Robot " + id
                            + " ha terminado de soldar.");

                } finally {
                    central.liberarEstacion(estacion);
                }

                registro.firmarCertificado(id);

                supervisor.comprobarAlerta();

                System.out.println("Robot " + id
                        + " ha finalizado un coche.");

                Thread.sleep(1000);
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Robot " + id + " interrumpido.");
        }
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.concurrency;

/**
 *
 * @author Javi
 */


import java.util.concurrent.Semaphore;

public class RegistroCalidad {

    private final Semaphore mutex = new Semaphore(1);

    public void firmarCertificado(int idRobot)
            throws InterruptedException {

        mutex.acquire();

        try {
            System.out.println("Robot " + idRobot
                    + " firmando certificado de calidad...");

            Thread.sleep(1000);

            System.out.println("Certificado del robot "
                    + idRobot + " firmado correctamente.");

        } finally {
            mutex.release();
        }
    }
}

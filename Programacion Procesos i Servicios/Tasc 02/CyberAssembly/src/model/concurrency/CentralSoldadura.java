/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Javi
 */


package model.concurrency;

import java.util.concurrent.Semaphore;

public class CentralSoldadura {

    private final Semaphore semaforo;
    private final boolean[] estacionesOcupadas;
    private final boolean[] estacionesAveriadas;

    public CentralSoldadura(int numeroEstaciones) {
        semaforo = new Semaphore(numeroEstaciones);
        estacionesOcupadas = new boolean[numeroEstaciones];
        estacionesAveriadas = new boolean[numeroEstaciones];
    }

    public int ocuparEstacion() throws InterruptedException {

        semaforo.acquire();

        synchronized (this) {
            for (int i = 0; i < estacionesOcupadas.length; i++) {

                if (!estacionesOcupadas[i] && !estacionesAveriadas[i]) {
                    estacionesOcupadas[i] = true;
                    return i;
                }
            }
        }

        semaforo.release();
        throw new IllegalStateException("No hay estaciones disponibles");
    }

    public void liberarEstacion(int numeroEstacion) {

        synchronized (this) {
            estacionesOcupadas[numeroEstacion] = false;
        }

        semaforo.release();
    }

    public int getNumeroEstaciones() {
        return estacionesOcupadas.length;
    }

    public void averiarEstacion(int numeroEstacion)
            throws InterruptedException {

        semaforo.acquire();

        synchronized (this) {

            if (numeroEstacion >= 0
                    && numeroEstacion < estacionesOcupadas.length
                    && !estacionesOcupadas[numeroEstacion]
                    && !estacionesAveriadas[numeroEstacion]) {

                estacionesAveriadas[numeroEstacion] = true;

                System.out.println("¡Avería en la estación "
                        + numeroEstacion + "!");

                return;
            }

            for (int i = 0; i < estacionesOcupadas.length; i++) {

                if (!estacionesOcupadas[i] && !estacionesAveriadas[i]) {
                    estacionesAveriadas[i] = true;

                    System.out.println("¡Avería en la estación "
                            + i + "!");

                    return;
                }
            }
        }

        semaforo.release();
    }

    public boolean repararEstacion() {

        synchronized (this) {

            for (int i = 0; i < estacionesAveriadas.length; i++) {

                if (estacionesAveriadas[i]) {

                    estacionesAveriadas[i] = false;

                    System.out.println("Estación " + i
                            + " reparada y disponible.");

                    semaforo.release();
                    return true;
                }
            }
        }

        return false;
    }

    public synchronized int getEstacionesOcupadas() {

        int ocupadas = 0;

        for (boolean ocupada : estacionesOcupadas) {
            if (ocupada) {
                ocupadas++;
            }
        }

        return ocupadas;
    }
}

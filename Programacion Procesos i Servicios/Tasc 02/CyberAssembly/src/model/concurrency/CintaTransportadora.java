/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.concurrency;

/**
 *
 * @author Javi
 */

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class CintaTransportadora {

    private final Queue<String> baterias = new LinkedList<>();
    private final int capacidad;

    private final ReentrantLock lock = new ReentrantLock();
    private final Condition cintaNoLlena = lock.newCondition();
    private final Condition cintaNoVacia = lock.newCondition();

    public CintaTransportadora(int capacidad) {
        this.capacidad = capacidad;
    }

    public void ponerBateria(String bateria) throws InterruptedException {

        lock.lock();

        try {
            while (baterias.size() == capacidad) {
                cintaNoLlena.await();
            }

            baterias.add(bateria);
            System.out.println("AGV ha colocado una batería: " + bateria);

            cintaNoVacia.signal();

        } finally {
            lock.unlock();
        }
    }

    public String recogerBateria() throws InterruptedException {

        lock.lock();

        try {
            while (baterias.isEmpty()) {
                cintaNoVacia.await();
            }

            String bateria = baterias.poll();

            cintaNoLlena.signal();

            return bateria;

        } finally {
            lock.unlock();
        }
    }

    public int getCantidadBaterias() {

        lock.lock();

        try {
            return baterias.size();
        } finally {
            lock.unlock();
        }
    }
}

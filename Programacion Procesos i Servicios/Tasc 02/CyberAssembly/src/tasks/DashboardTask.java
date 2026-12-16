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
import view.ConsoleView;

public class DashboardTask implements Runnable {

    private final ConsoleView vista;
    private final CentralSoldadura central;
    private final CintaTransportadora cinta;
    private final SupervisorCentral supervisor;

    public DashboardTask(CentralSoldadura central,
            CintaTransportadora cinta,
            SupervisorCentral supervisor) {

        this.central = central;
        this.cinta = cinta;
        this.supervisor = supervisor;
        this.vista = new ConsoleView();
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                vista.mostrarEstado(central, cinta, supervisor);
                Thread.sleep(2000);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Dashboard finalizado.");
        }
    }
}

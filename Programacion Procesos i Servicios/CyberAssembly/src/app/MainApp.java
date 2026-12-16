/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

/**
 *
 * @author Javi
 */



import model.concurrency.CentralSoldadura;
import model.concurrency.CintaTransportadora;
import model.concurrency.SupervisorCentral;
import model.concurrency.RegistroCalidad;

import tasks.RobotTask;
import tasks.AGVTask;
import tasks.SensorAvariesTask;
import tasks.TecnicManteniment;
import tasks.DashboardTask;

public class MainApp {

    public static void main(String[] args) {

        CentralSoldadura central = new CentralSoldadura(3);
        CintaTransportadora cinta = new CintaTransportadora(4);
        SupervisorCentral supervisor = new SupervisorCentral();
        RegistroCalidad registro = new RegistroCalidad();

        // Crear los robots
        Thread[] robots = new Thread[3];

        for (int i = 0; i < robots.length; i++) {
            robots[i] = new Thread(
                    new RobotTask(i + 1, central, cinta, supervisor, registro)
            );
        }

        // Crear los AGV
        Thread[] agvs = new Thread[2];

        for (int i = 0; i < agvs.length; i++) {
            agvs[i] = new Thread(
                    new AGVTask(i + 1, cinta)
            );
        }

        // Crear el sensor de averías
        Thread sensor = new Thread(new SensorAvariesTask(central));
        sensor.setDaemon(true);

        // Crear el técnico de mantenimiento
        Thread tecnico = new Thread(new TecnicManteniment(central));

        // Crear el dashboard
        Thread dashboard = new Thread(
                new DashboardTask(central, cinta, supervisor)
        );

        // Crear una alerta de sobrecalentamiento de prueba
        Thread alerta = new Thread(() -> {

            try {
                Thread.sleep(7000);

                supervisor.activarAlerta();

                Thread.sleep(4000);

                supervisor.resolverAlerta();

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        System.out.println("==================================");
        System.out.println("   INICIANDO FABRICA CYBERASSEMBLY");
        System.out.println("==================================");

        // Iniciar los hilos auxiliares
        sensor.start();
        tecnico.start();
        dashboard.start();
        alerta.start();

        // Iniciar los AGV
        for (Thread agv : agvs) {
            agv.start();
        }

        // Iniciar los robots
        for (Thread robot : robots) {
            robot.start();
        }

        try {
            // Esperar a que terminen los AGV
            for (Thread agv : agvs) {
                agv.join();
            }

            // Esperar a que terminen los robots
            for (Thread robot : robots) {
                robot.join();
            }

            // Esperar a que termine la alerta
            alerta.join();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Simulación interrumpida.");

        } finally {

            // Detener los hilos auxiliares
            sensor.interrupt();
            tecnico.interrupt();
            dashboard.interrupt();

            try {
                tecnico.join();
                dashboard.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("\n==================================");
        System.out.println("   FABRICA CYBERASSEMBLY FINALIZADA");
        System.out.println("==================================");
    }
}

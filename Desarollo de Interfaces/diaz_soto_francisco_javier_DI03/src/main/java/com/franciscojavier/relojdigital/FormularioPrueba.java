

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */




package com.franciscojavier.relojdigital;

/**
 *
 * @author Javi
 */


import java.awt.BorderLayout; import java.awt.GridLayout; import javax.swing.*;

public class FormularioPrueba extends JFrame {
 
    private final RelojDigital reloj=new RelojDigital();
 
    private final JCheckBox formato24=new JCheckBox("Formato 24 horas",true), activar=new JCheckBox("Activar alarma");

    private final JSpinner hora=new JSpinner(new SpinnerNumberModel(8,0,23,1)), minuto=new JSpinner(new SpinnerNumberModel(0,0,59,1));

    private final JTextField mensaje=new JTextField("¡Es la hora de la alarma!");

    public FormularioPrueba(){

     super("Prueba del componente Reloj digital"); JPanel panel=new JPanel(new GridLayout(0,2,8,8)); panel.setBorder(BorderFactory.createTitledBorder("Configuración"));
  panel.add(formato24);panel.add(activar);panel.add(new JLabel("Hora (0-23):"));panel.add(hora);panel.add(new JLabel("Minuto (0-59):"));panel.add(minuto);panel.add(new JLabel("Mensaje:"));panel.add(mensaje);
  JButton aplicar=new JButton("Aplicar configuración");panel.add(aplicar);
  setLayout(new BorderLayout(8,8));add(reloj,BorderLayout.NORTH);add(panel,BorderLayout.CENTER);
  formato24.addActionListener(e->reloj.setFormato24Horas(formato24.isSelected()));
  aplicar.addActionListener(e->{reloj.setFormato24Horas(formato24.isSelected());reloj.setHoraAlarma((Integer)hora.getValue());reloj.setMinutoAlarma((Integer)minuto.getValue());reloj.setMensajeAlarma(mensaje.getText());reloj.setAlarmaActiva(activar.isSelected());JOptionPane.showMessageDialog(this,"Configuración aplicada.");});
  activar.addActionListener(e->reloj.setAlarmaActiva(activar.isSelected()));
  reloj.addRelojDigitalListener(ev->JOptionPane.showMessageDialog(this,ev.getMensaje(),"Alarma",JOptionPane.INFORMATION_MESSAGE));
  setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);setSize(430,280);setLocationRelativeTo(null);
 }

    public static void main(String[] args){SwingUtilities.invokeLater(()->new FormularioPrueba().setVisible(true));}
}
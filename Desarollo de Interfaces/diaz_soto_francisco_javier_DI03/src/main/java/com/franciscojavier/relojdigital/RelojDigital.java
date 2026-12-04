
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */




package com.franciscojavier.relojdigital;

/**
 *
 * @author Javi
 */


import java.awt.BorderLayout; import java.awt.Font; import java.time.LocalTime; import java.time.LocalDate; import java.time.format.DateTimeFormatter;
import java.util.ArrayList; import java.util.List; import javax.swing.JLabel; import javax.swing.JPanel; import javax.swing.SwingConstants; import javax.swing.Timer;


        public class RelojDigital extends JPanel {
 
            private boolean formato24Horas=true, alarmaActiva=false;
 
            private int horaAlarma=8, minutoAlarma=0;
 
            private String mensajeAlarma="¡La alarma ha sonado!";

            private final JLabel etiquetaHora; private final Timer temporizador;
 
            private final List<RelojDigitalListener> listeners=new ArrayList<RelojDigitalListener>();
 
            private String ultimoDisparo="";
 
            public RelojDigital(){
  
       
                setLayout(new BorderLayout()); etiquetaHora=new JLabel("",SwingConstants.CENTER);
  
                etiquetaHora.setFont(new Font("Arial",Font.BOLD,32)); add(etiquetaHora,BorderLayout.CENTER);
 
                setPreferredSize(new java.awt.Dimension(250,85)); actualizarHora();
  
                temporizador=new Timer(1000,e->{actualizarHora();comprobarAlarma();}); temporizador.setInitialDelay(0); temporizador.start();
 }
 
            private void actualizarHora(){
 
                DateTimeFormatter f=formato24Horas?DateTimeFormatter.ofPattern("HH:mm:ss"):DateTimeFormatter.ofPattern("hh:mm:ss a");
  
                etiquetaHora.setText(LocalTime.now().format(f));
 }
 
            private void comprobarAlarma(){
  
                if(!alarmaActiva)return; LocalTime ahora=LocalTime.now();
  
                if(ahora.getHour()==horaAlarma && ahora.getMinute()==minutoAlarma){
  
                    String id=LocalDate.now()+"-"+horaAlarma+"-"+minutoAlarma;
   
                    if(!id.equals(ultimoDisparo)){ultimoDisparo=id; RelojDigitalEvent ev=new RelojDigitalEvent(this,mensajeAlarma,horaAlarma,minutoAlarma);
   
                    for(RelojDigitalListener l:new ArrayList<RelojDigitalListener>(listeners))l.alarmaActivada(ev);
  
   }
  
 
  }

            }

            
            
            public boolean isFormato24Horas(){return formato24Horas;} public void setFormato24Horas(boolean v){formato24Horas=v;actualizarHora();}

            public boolean isAlarmaActiva(){return alarmaActiva;} public void setAlarmaActiva(boolean v){alarmaActiva=v;if(!v)ultimoDisparo="";}
 
            public int getHoraAlarma(){return horaAlarma;} public void setHoraAlarma(int v){if(v<0||v>23)throw new IllegalArgumentException("La hora debe estar entre 0 y 23.");horaAlarma=v;ultimoDisparo="";}
 
            public int getMinutoAlarma(){return minutoAlarma;} public void setMinutoAlarma(int v){if(v<0||v>59)throw new IllegalArgumentException("Los minutos deben estar entre 0 y 59.");minutoAlarma=v;ultimoDisparo="";}

            public String getMensajeAlarma(){return mensajeAlarma;} public void setMensajeAlarma(String v){mensajeAlarma=v==null?"":v;}
 
            public void addRelojDigitalListener(RelojDigitalListener l){if(l!=null&&!listeners.contains(l))listeners.add(l);}

            public void removeRelojDigitalListener(RelojDigitalListener l){listeners.remove(l);}

 
            public void detenerReloj(){temporizador.stop();} public void iniciarReloj(){if(!temporizador.isRunning())temporizador.start();}

        }
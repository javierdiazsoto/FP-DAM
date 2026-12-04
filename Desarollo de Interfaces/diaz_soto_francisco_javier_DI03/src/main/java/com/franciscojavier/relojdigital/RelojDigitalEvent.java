
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */




package com.franciscojavier.relojdigital;

/**
 *
 * @author Javi
 */


import java.util.EventObject;

public class RelojDigitalEvent extends EventObject {
 
    private final String mensaje; private final int hora; private final int minuto;
 
    public RelojDigitalEvent(Object source,String mensaje,int hora,int minuto){super(source);this.mensaje=mensaje;this.hora=hora;this.minuto=minuto;}

    public String getMensaje(){return mensaje;} public int getHora(){return hora;} public int getMinuto(){return minuto;}
}
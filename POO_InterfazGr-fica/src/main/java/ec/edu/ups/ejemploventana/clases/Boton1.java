/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.ejemploventana.clases;
import java.awt.Button;
import java.awt.Frame;

/**
 *
 * @author LAB_04
 */
public class Boton1 {
    public static void main(String[] args){
        Frame miVentana = new Frame();
        Button botonHola = new Button("Hola");
        miVentana.setSize(400,200);
        miVentana.setTitle("Ventana con boton");
        miVentana.setVisible(true);        
        miVentana.add(botonHola);
        
        botonHola.addMouseListener(new EsquemaRaton());
        botonHola.addKeyListener(new InterrupcionesDeTeclado());
        
        miVentana.addWindowListener(new InterrupcionesDeVentana());
        
        botonHola.addActionListener(new InterrupcionesDeAccion());
        botonHola.addFocusListener(new InterrupcionesDeEnfoque());
        
    } 
}

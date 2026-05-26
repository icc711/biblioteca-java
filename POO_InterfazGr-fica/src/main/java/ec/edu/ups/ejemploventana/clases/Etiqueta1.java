/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.ejemploventana.clases;

import java.awt.Label;
import java.awt.Frame;

/**
 *
 * @author LAB_04
 */
public class Etiqueta1 {
    public static void main(String [] args){
        Frame miMarco = new Frame();
        Label titulo = new Label(" == Notas de Matemática");
        
        miMarco.add(titulo);
        
        miMarco.setSize(200,100);
        miMarco.setTitle("Ventana con etiqueta");
        miMarco.setVisible(true);
        
        miMarco.addKeyListener(new InterrupcionesDeTeclado());
        miMarco.addWindowListener(new InterrupcionesDeVentana());

    }   
}

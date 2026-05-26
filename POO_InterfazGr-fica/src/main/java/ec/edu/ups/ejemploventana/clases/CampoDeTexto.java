/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.ejemploventana.clases;

import java.awt.Panel;
import java.awt.TextField;
import java.awt.Frame;

/**
 *
 * @author LAB_04
 */
public class CampoDeTexto {
    
    public static void main(String []args){
        Frame miMarco = new Frame();
        Panel entradaDeDatos = new Panel();
        TextField nombre = new TextField(35);
        TextField apellidos = new TextField(35);
        TextField nacionalidad = new TextField("Española", 35);
        
        entradaDeDatos.add(nombre);
        entradaDeDatos.add(apellidos);
        entradaDeDatos.add(nacionalidad);
        
        miMarco.add(entradaDeDatos);
        miMarco.setSize(500, 130);
        miMarco.setTitle("Ventana con campos de texto");
        miMarco.setVisible(true);
        
        miMarco.addKeyListener(new InterrupcionesDeTeclado());
        miMarco.addWindowListener(new InterrupcionesDeVentana());
    }    
}

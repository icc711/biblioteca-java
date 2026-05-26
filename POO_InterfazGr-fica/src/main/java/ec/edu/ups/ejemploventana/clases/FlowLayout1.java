/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.ejemploventana.clases;
import java.awt.Button;
import java.awt.Frame;
import java.awt.Panel;
import java.awt.FlowLayout;
import java.awt.event.KeyAdapter;

/**
 *
 * @author LAB_04
 */
public class FlowLayout1 extends KeyAdapter {
    public static void main(String [] args){
        Frame miVentana = new Frame();
        Panel miPanel = new Panel();
        FlowLayout posicionamientoSecuencial = new FlowLayout();
        Button botonA = new Button("Primer boton");
        Button botonB = new Button("Segundo boton");
        Button botonC = new Button("Tercero boton");
        Button botonD = new Button("Cuarto boton");
        
        
        miPanel.setLayout(posicionamientoSecuencial);
        miVentana.add(miPanel);
        
        miPanel.add(botonA);
        miPanel.add(botonB);
        miPanel.add(botonC);
        miPanel.add(botonD);
        
        
        miVentana.setSize(300, 100);
        miVentana.setTitle("Ventana con flow layout");
        miVentana.setVisible(true);
        
        botonA.addMouseListener(new EsquemaRaton());
        botonB.addMouseListener(new EsquemaRaton());
        botonC.addMouseListener(new EsquemaRaton());
        botonD.addMouseListener(new EsquemaRaton());
        
        botonA.addKeyListener(new FlowLayout1());
        botonB.addKeyListener(new FlowLayout1());
        botonC.addKeyListener(new FlowLayout1());
        botonD.addKeyListener(new FlowLayout1());
        
        miVentana.addWindowListener(new InterrupcionesDeVentana());
        botonA.addActionListener(new InterrupcionesDeAccion());
        botonB.addActionListener(new InterrupcionesDeAccion());
        botonC.addActionListener(new InterrupcionesDeAccion());
        botonD.addActionListener(new InterrupcionesDeAccion());
    }
    
}

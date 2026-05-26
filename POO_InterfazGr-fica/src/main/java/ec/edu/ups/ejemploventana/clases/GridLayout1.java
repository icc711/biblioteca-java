/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.ejemploventana.clases;
import java.awt.Button;
import java.awt.Panel;
import java.awt.Frame;
import java.awt.GridLayout;

/**
 *
 * @author LAB_04
 */
public class GridLayout1 {

    public static void main(String [] args){
        Frame miVentana = new Frame();
        Panel miPanel = new Panel();
        GridLayout matriz = new GridLayout(2, 3);
        Button[] botones = new Button[6];
        
        for (int i = 0; i < 6; i++){
            botones[i] = new Button("Boton " + i);
        }
        miPanel.setLayout(matriz);
        for (int i = 0; i < 6; i++){
            botones[i].addMouseListener(new EsquemaRaton());
            botones[i].addKeyListener(new InterrupcionesDeTeclado());
            botones[i].addActionListener(new InterrupcionesDeAccion());
            miVentana.addWindowListener(new InterrupcionesDeVentana());

            miPanel.add(botones[i]);
        }
        
        miVentana.add(miPanel);
        miVentana.setSize(300, 100);
        miVentana.setTitle("Ventana con GridLayout");
        miVentana.setVisible(true);   
    } 
}

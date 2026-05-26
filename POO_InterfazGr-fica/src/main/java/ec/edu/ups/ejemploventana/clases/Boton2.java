/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.ejemploventana.clases;
import java.awt.Frame;
import java.awt.Button;
import java.awt.Checkbox;
import java.awt.Panel;
/**
 *
 * @author LAB_04
 */
public class Boton2 {
    public static void main(String []args){
        Frame miVentana = new Frame();
        Panel miPanel = new Panel();

        Checkbox diesel = new Checkbox("Diesel", true);
        Checkbox farosXenon = new Checkbox("Faros de Xenon", false);
        Checkbox llantasAleacion = new Checkbox("Llantas de aleacion", false);
        Checkbox pinturaMetalizada = new Checkbox("Pintura Metalizada", true);
        
        Button botonArea = new Button("Calcular area: ");
        Button botonPerimetro = new Button("Calcular perimetro: ");
        
        miVentana.setSize(400, 200);
        miVentana.setTitle("Ventana con botones");
        miVentana.setVisible(true);
        miVentana.add(miPanel);
        
        miPanel.add(botonArea);
        miPanel.add(botonPerimetro);
        miPanel.add(diesel);
        miPanel.add(farosXenon);
        miPanel.add(llantasAleacion);
        miPanel.add(pinturaMetalizada);
   
        botonArea.addMouseListener(new EsquemaRaton());
        botonPerimetro.addMouseListener(new EsquemaRaton());
        
        botonArea.addKeyListener(new InterrupcionesDeTeclado());
        botonPerimetro.addKeyListener(new InterrupcionesDeTeclado());
        
        miVentana.addWindowListener(new InterrupcionesDeVentana());
        botonArea.addActionListener(new InterrupcionesDeAccion());
        botonPerimetro.addActionListener(new InterrupcionesDeAccion());
        
        botonArea.addFocusListener(new InterrupcionesDeEnfoque());
        botonPerimetro.addFocusListener(new InterrupcionesDeEnfoque());        
    
        diesel.addItemListener(new InterrupcionesDeElemento());
        farosXenon.addItemListener(new InterrupcionesDeElemento());
        llantasAleacion.addItemListener(new InterrupcionesDeElemento());
        pinturaMetalizada.addItemListener(new InterrupcionesDeElemento());
    }       
}

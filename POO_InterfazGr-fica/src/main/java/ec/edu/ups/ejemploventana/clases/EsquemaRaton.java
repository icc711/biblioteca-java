/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.ejemploventana.clases;

import java.awt.event.MouseListener;
import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.Frame;
import java.awt.Panel;
import java.awt.TextField;



/**
 *
 * @author LAB_04
 */
public  class EsquemaRaton implements MouseListener {

    @Override
    public void mouseClicked(MouseEvent evento) {
        Frame miFrame = new Frame();
        Panel miPanelito = new Panel();
        TextField nombre = new TextField(15);
        
        miFrame.add(miPanelito);        
        miPanelito.add(nombre);
        miPanelito.setSize(400, 150);
        miPanelito.setVisible(true);    
        
    }

    @Override
    public void mousePressed(MouseEvent evento) {
    }

    @Override
    public void mouseReleased(MouseEvent evento) {
    }

    @Override
    public void mouseEntered(MouseEvent evento) {
        evento.getComponent().setBackground(Color.green);
        
    }

    @Override
    public void mouseExited(MouseEvent evento) {
        evento.getComponent().setBackground(Color.LIGHT_GRAY);
    }
    
}

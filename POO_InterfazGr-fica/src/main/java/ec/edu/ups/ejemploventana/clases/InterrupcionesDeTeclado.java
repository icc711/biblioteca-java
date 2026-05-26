/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.ejemploventana.clases;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 *
 * @author Lenovo
 */
public class InterrupcionesDeTeclado extends KeyAdapter{
    
    @Override
    public void keyTyped(KeyEvent e){
        System.out.println(e.getKeyChar());
        if(e.getKeyChar()=='*'){
            System.exit(0);
        }
    }    
}

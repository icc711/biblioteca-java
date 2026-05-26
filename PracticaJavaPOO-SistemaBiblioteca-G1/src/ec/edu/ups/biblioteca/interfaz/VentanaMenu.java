/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.biblioteca.interfaz;

import java.awt.*;
import java.awt.event.*;

/**
 *
 * @author Lenovo
 */
public class VentanaMenu implements ActionListener, WindowListener {

    Frame miVentana;
    Panel panelTitulo, panelBotones;
    Label lbTitulo;
    Button btnUsuario, btnLibro, btnPrestamo, btnDevolucion, btnSalir;

    EsquemaDeRaton er = new EsquemaDeRaton();

    public VentanaMenu() {
        miVentana = new Frame("Sistema Biblioteca");
        miVentana.setSize(350, 320);
        miVentana.setLayout(new BorderLayout());

        panelTitulo = new Panel(new FlowLayout(FlowLayout.CENTER));
        lbTitulo = new Label("SISTEMA DE BIBLIOTECA");
        panelTitulo.add(lbTitulo);

        panelBotones = new Panel(new GridLayout(5, 1, 8, 8));

        btnUsuario = new Button("Registrar Usuario");
        btnLibro = new Button("Registrar Libro");
        btnPrestamo = new Button("Registrar Préstamo");
        btnDevolucion = new Button("Registrar Devolución");
        btnSalir = new Button("Salir");

        panelBotones.add(btnUsuario);
        panelBotones.add(btnLibro);
        panelBotones.add(btnPrestamo);
        panelBotones.add(btnDevolucion);
        panelBotones.add(btnSalir);

        // ── ActionListener ───────────────────────────────
        btnUsuario.addActionListener(this);
        btnLibro.addActionListener(this);
        btnPrestamo.addActionListener(this);
        btnDevolucion.addActionListener(this);
        btnSalir.addActionListener(this);

        // agrega EsquemaRaton 
        btnUsuario.addMouseListener(er);
        btnLibro.addMouseListener(er);
        btnPrestamo.addMouseListener(er);
        btnDevolucion.addMouseListener(er);
        btnSalir.addMouseListener(er);

        // agrega WindowListener 
        miVentana.addWindowListener(this);

        // agrega miVentana
        Panel panelCentro = new Panel(new FlowLayout());
        panelCentro.add(panelBotones);

        miVentana.add(panelTitulo, BorderLayout.NORTH);
        miVentana.add(panelBotones, BorderLayout.CENTER);
        miVentana.setLocationRelativeTo(null);
        miVentana.setVisible(true);
    }

    // ── ActionListener ───────────────────────────────────
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnUsuario) {
        // new VentanaUsuario();
        System.out.println("Usuario");

    } else if (e.getSource() == btnLibro) {
        // new VentanaLibro();
        System.out.println("Libro");

    } else if (e.getSource() == btnPrestamo) {
        // new VentanaPrestamo();
        System.out.println("Prestamo");

    } else if (e.getSource() == btnDevolucion) {
        System.out.println("Devolucion");

    } else if (e.getSource() == btnSalir) {
        miVentana.dispose();
        System.exit(0);
    }
    }

    // agrega WindowListener 
    @Override
    public void windowClosing(WindowEvent e) {
        miVentana.dispose();
        System.exit(0);
    }

    @Override
    public void windowOpened(WindowEvent e) {
    }

    @Override
    public void windowClosed(WindowEvent e) {
    }

    @Override
    public void windowIconified(WindowEvent e) {
    }

    @Override
    public void windowDeiconified(WindowEvent e) {
    }

    @Override
    public void windowActivated(WindowEvent e) {
    }

    @Override
    public void windowDeactivated(WindowEvent e) {
    }

    public static void main(String[] args){
        new VentanaMenu();
    }
    
}
    
    


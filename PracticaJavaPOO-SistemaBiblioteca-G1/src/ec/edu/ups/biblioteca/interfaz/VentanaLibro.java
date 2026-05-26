/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.biblioteca.interfaz;

import ec.edu.ups.biblioteca.clases.Autor;
import ec.edu.ups.biblioteca.clases.Libro;
import java.awt.event.*;
import java.awt.*;

/**
 *
 * @author Lenovo
 */
public class VentanaLibro implements ActionListener, KeyListener, WindowListener {
    Frame miVentana;
    Panel panelTitulo, panelCampos, panelBotones;

    Label lblTitulo, lblNacionalidad, lblTituloLibro, lblAutor, lblAnio,
            lblEditorial, lblGenero, lblEjemplares;

    TextField txtTituloLibro, txtNacionalidad, txtAutor, txtAnio,
            txtEditorial, txtGenero, txtEjemplares;

    Button btnGuardar, btnLimpiar, btnCerrar;

    EsquemaDeRaton er = new EsquemaDeRaton();

    Libro libro;
    Autor autor;

    public VentanaLibro() {

        miVentana = new Frame("Registrar Libro");
        miVentana.setSize(420, 420);
        miVentana.setLayout(new BorderLayout());

        // Título (FlowLayout) 
        panelTitulo = new Panel(new FlowLayout(FlowLayout.CENTER));
        lblTitulo = new Label("REGISTRO DE LIBRO");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 14));
        panelTitulo.add(lblTitulo);

        // Campos (GridLayout 6 filas, 2 columnas) 
        panelCampos = new Panel(new GridLayout(7, 2, 8, 8));

        
        lblTituloLibro = new Label("Título:");
        lblAutor = new Label("Autor:");
        lblAnio = new Label("Año de publicación:");
        lblEditorial = new Label("Editorial:");
        lblGenero = new Label("Género:");
        lblEjemplares = new Label("Num. ejemplares:");
        lblNacionalidad = new Label("Nacionalidad del autor:");

        txtTituloLibro = new TextField();
        txtAutor = new TextField();
        txtAnio = new TextField();
        txtEditorial = new TextField();
        txtGenero = new TextField();
        txtEjemplares = new TextField();
        txtNacionalidad = new TextField();

        panelCampos.add(lblTituloLibro);
        panelCampos.add(txtTituloLibro);
        panelCampos.add(lblAutor);
        panelCampos.add(txtAutor);
        panelCampos.add(lblAnio);
        panelCampos.add(txtAnio);
        panelCampos.add(lblEditorial);
        panelCampos.add(txtEditorial);
        panelCampos.add(lblGenero);
        panelCampos.add(txtGenero);
        panelCampos.add(lblEjemplares);
        panelCampos.add(txtEjemplares);
        panelCampos.add(lblNacionalidad);
        panelCampos.add(txtNacionalidad);

        // implementar Botones (FlowLayout) 
        panelBotones = new Panel(new FlowLayout(FlowLayout.CENTER));

        btnGuardar = new Button("Guardar");
        btnLimpiar = new Button("Limpiar");
        btnCerrar = new Button("Cerrar");

        panelBotones.add(btnGuardar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCerrar);

        // implementar ActionListener 
        btnGuardar.addActionListener(this);
        btnLimpiar.addActionListener(this);
        btnCerrar.addActionListener(this);

        // implementar KeyListener 
        txtTituloLibro.addKeyListener(this);
        txtAutor.addKeyListener(this);
        txtAnio.addKeyListener(this);
        txtEditorial.addKeyListener(this);
        txtGenero.addKeyListener(this);
        txtEjemplares.addKeyListener(this);
        txtNacionalidad.addKeyListener(this);

        // implementar EsquemaRaton 
        btnGuardar.addMouseListener(er);
        btnLimpiar.addMouseListener(er);
        btnCerrar.addMouseListener(er);

        // implementar WindowListener 
        miVentana.addWindowListener(this);

        // armar miVentana 
        miVentana.add(panelTitulo, BorderLayout.NORTH);
        miVentana.add(panelCampos, BorderLayout.CENTER);
        miVentana.add(panelBotones, BorderLayout.SOUTH);
        miVentana.setLocationRelativeTo(null);
        miVentana.setVisible(true);
    }

    // ActionListener 
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnGuardar) {
            // Validar campos obligatorios
            if (txtTituloLibro.getText().isEmpty() || txtAutor.getText().isEmpty()) {
                System.out.println("Error: título y autor son obligatorios.");
                return;
            }
            // Crear objeto Autor
            autor = new Autor(txtAutor.getText(),txtNacionalidad.getText(), java.time.LocalDate.now());
            // Crear objeto Libro con el Autor adentro
            libro = new Libro(
                    txtTituloLibro.getText(),
                    Integer.parseInt(txtAnio.getText().isEmpty() ? "0" : txtAnio.getText()),
                    txtEditorial.getText(),
                    txtGenero.getText(),
                    Integer.parseInt(txtEjemplares.getText().isEmpty() ? "0" : txtEjemplares.getText())
            );
            libro.getAutores().add(autor);
            System.out.println("Libro guardado: " + libro.getTitulo()
                    + " - Autor: " + autor.getNombre());

        } else if (e.getSource() == btnLimpiar) {
            txtTituloLibro.setText("");
            txtAutor.setText("");
            txtAnio.setText("");
            txtEditorial.setText("");
            txtGenero.setText("");
            txtEjemplares.setText("");
            txtTituloLibro.requestFocus();

        } else if (e.getSource() == btnCerrar) {
            miVentana.dispose();
        }
    }

    // ── KeyListener (Enter avanza al siguiente campo) ────
    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            if (e.getSource() == txtTituloLibro) {
                txtAutor.requestFocus();
            }else if(e.getSource() == txtAutor) {
                txtAnio.requestFocus();
            }else if(e.getSource() == txtAnio) {
                txtEditorial.requestFocus();
            }else if(e.getSource() == txtEditorial) {
                txtGenero.requestFocus();
            }else if(e.getSource() == txtGenero) {
                txtEjemplares.requestFocus();
            }else if(e.getSource() == txtEjemplares) {
                btnGuardar.requestFocus();
            }else if(e.getSource() == txtAutor){
                txtNacionalidad.requestFocus();                
            }else if(e.getSource() == txtNacionalidad){
                txtAnio.requestFocus();
            }    
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    // ── WindowListener ───────────────────────────────────
    @Override
    public void windowClosing(WindowEvent e) {
        miVentana.dispose();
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
  
    public static void main(String args []){
        new VentanaLibro();
    }
    
}

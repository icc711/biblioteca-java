/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.biblioteca.interfaz;
import ec.edu.ups.biblioteca.clases.Autor;
import ec.edu.ups.biblioteca.clases.EjemplarLibro;
import ec.edu.ups.biblioteca.clases.Libro;
import ec.edu.ups.biblioteca.clases.Prestamo;
import ec.edu.ups.biblioteca.clases.Usuario;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;

/**
 *
 * @author Lenovo
 */

public class VentanaPrestamo implements ActionListener, KeyListener, WindowListener {

    Frame miVentana;
    Panel panelTitulo, panelCampos, panelBotones;

    Label lblTitulo, lblNombreU, lblCedulaU, lblCorreoU,
          lblTituloL, lblEditorial, lblGenero,
          lblAutor, lblCodigo, lblFechaInicio, lblFechaDevol;

    TextField txtNombreU, txtCedulaU, txtCorreoU,
              txtTituloL, txtEditorial, txtGenero,
              txtAutor, txtCodigo, txtFechaInicio, txtFechaDevol;

    Button btnGuardar, btnLimpiar, btnCerrar;

    EsquemaDeRaton er = new EsquemaDeRaton();

    Prestamo prestamo;

    public VentanaPrestamo() {

        miVentana = new Frame("Registrar Préstamo");
        miVentana.setSize(450, 580);
        miVentana.setLayout(new BorderLayout());

        // ── Título (FlowLayout) ──────────────────────────
        panelTitulo = new Panel(new FlowLayout(FlowLayout.CENTER));
        lblTitulo = new Label("REGISTRO DE PRÉSTAMO");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 14));
        panelTitulo.add(lblTitulo);

        // ── Campos (GridLayout 10 filas, 2 columnas) ─────
        panelCampos = new Panel(new GridLayout(10, 2, 8, 8));

        lblNombreU    = new Label("Nombre usuario:");
        lblCedulaU    = new Label("Cédula usuario:");
        lblCorreoU    = new Label("Correo usuario:");
        lblTituloL    = new Label("Título libro:");
        lblEditorial  = new Label("Editorial:");
        lblGenero     = new Label("Género:");
        lblAutor      = new Label("Autor:");
        lblCodigo     = new Label("Código préstamo:");
        lblFechaInicio= new Label("Fecha inicio (aaaa-mm-dd):");
        lblFechaDevol = new Label("Fecha devolución (aaaa-mm-dd):");

        txtNombreU    = new TextField();
        txtCedulaU    = new TextField();
        txtCorreoU    = new TextField();
        txtTituloL    = new TextField();
        txtEditorial  = new TextField();
        txtGenero     = new TextField();
        txtAutor      = new TextField();
        txtCodigo     = new TextField();
        txtFechaInicio= new TextField();
        txtFechaDevol = new TextField();

        panelCampos.add(lblNombreU);     panelCampos.add(txtNombreU);
        panelCampos.add(lblCedulaU);     panelCampos.add(txtCedulaU);
        panelCampos.add(lblCorreoU);     panelCampos.add(txtCorreoU);
        panelCampos.add(lblTituloL);     panelCampos.add(txtTituloL);
        panelCampos.add(lblEditorial);   panelCampos.add(txtEditorial);
        panelCampos.add(lblGenero);      panelCampos.add(txtGenero);
        panelCampos.add(lblAutor);       panelCampos.add(txtAutor);
        panelCampos.add(lblCodigo);      panelCampos.add(txtCodigo);
        panelCampos.add(lblFechaInicio); panelCampos.add(txtFechaInicio);
        panelCampos.add(lblFechaDevol);  panelCampos.add(txtFechaDevol);

        // ── Botones (FlowLayout) ─────────────────────────
        panelBotones = new Panel(new FlowLayout(FlowLayout.CENTER));

        btnGuardar = new Button("Guardar");
        btnLimpiar = new Button("Limpiar");
        btnCerrar  = new Button("Cerrar");

        panelBotones.add(btnGuardar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCerrar);

        // ── ActionListener ───────────────────────────────
        btnGuardar.addActionListener(this);
        btnLimpiar.addActionListener(this);
        btnCerrar.addActionListener(this);

        // ── KeyListener ──────────────────────────────────
        txtNombreU.addKeyListener(this);
        txtCedulaU.addKeyListener(this);
        txtCorreoU.addKeyListener(this);
        txtTituloL.addKeyListener(this);
        txtEditorial.addKeyListener(this);
        txtGenero.addKeyListener(this);
        txtAutor.addKeyListener(this);
        txtCodigo.addKeyListener(this);
        txtFechaInicio.addKeyListener(this);
        txtFechaDevol.addKeyListener(this);

        // ── EsquemaRaton ─────────────────────────────────
        btnGuardar.addMouseListener(er);
        btnLimpiar.addMouseListener(er);
        btnCerrar.addMouseListener(er);

        // ── WindowListener ───────────────────────────────
        miVentana.addWindowListener(this);

        // ── Armar ventana ────────────────────────────────
        miVentana.add(panelTitulo,  BorderLayout.NORTH);
        miVentana.add(panelCampos,  BorderLayout.CENTER);
        miVentana.add(panelBotones, BorderLayout.SOUTH);
        miVentana.setLocationRelativeTo(null);
        miVentana.setVisible(true);
    }

    // ── ActionListener ───────────────────────────────────
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnGuardar) {
            if (txtNombreU.getText().isEmpty() || txtCedulaU.getText().isEmpty()
                    || txtTituloL.getText().isEmpty()
                    || txtFechaInicio.getText().isEmpty()
                    || txtFechaDevol.getText().isEmpty()) {
                System.out.println("Error: nombre, cédula, título y fechas son obligatorios.");
                return;
            }

            // Construir objetos desde los campos
            Usuario usuario = new Usuario(
                txtNombreU.getText(),
                txtCedulaU.getText(),
                txtCorreoU.getText(),
                "activo"
            );

            Autor autor = new Autor(txtAutor.getText(), "", null);

            Libro libro = new Libro(
                txtTituloL.getText(),
                0,
                txtEditorial.getText(),
                txtGenero.getText(),
                1
            );
            libro.agregarAutor(autor);

            EjemplarLibro ejemplar = libro.getEjemplarDisponible();

            int codigo = txtCodigo.getText().isEmpty() ? 0
                         : Integer.parseInt(txtCodigo.getText());

            prestamo = new Prestamo(
                codigo,
                LocalDate.parse(txtFechaInicio.getText()),
                LocalDate.parse(txtFechaDevol.getText()),
                "Prestado",
                usuario,
                ejemplar
            );
            prestamo.registrar();

        } else if (e.getSource() == btnLimpiar) {
            txtNombreU.setText("");    txtCedulaU.setText("");
            txtCorreoU.setText("");    txtTituloL.setText("");
            txtEditorial.setText("");  txtGenero.setText("");
            txtAutor.setText("");      txtCodigo.setText("");
            txtFechaInicio.setText(""); txtFechaDevol.setText("");
            txtNombreU.requestFocus();

        } else if (e.getSource() == btnCerrar) {
            miVentana.dispose();
        }
    }

    // ── KeyListener ──────────────────────────────────────
    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            if      (e.getSource() == txtNombreU)    txtCedulaU.requestFocus();
            else if (e.getSource() == txtCedulaU)    txtCorreoU.requestFocus();
            else if (e.getSource() == txtCorreoU)    txtTituloL.requestFocus();
            else if (e.getSource() == txtTituloL)    txtEditorial.requestFocus();
            else if (e.getSource() == txtEditorial)  txtGenero.requestFocus();
            else if (e.getSource() == txtGenero)     txtAutor.requestFocus();
            else if (e.getSource() == txtAutor)      txtCodigo.requestFocus();
            else if (e.getSource() == txtCodigo)     txtFechaInicio.requestFocus();
            else if (e.getSource() == txtFechaInicio)txtFechaDevol.requestFocus();
            else if (e.getSource() == txtFechaDevol) btnGuardar.requestFocus();
        }
    }

    @Override public void keyTyped(KeyEvent e) {}
    @Override public void keyReleased(KeyEvent e) {}

    // ── WindowListener ───────────────────────────────────
    @Override
    public void windowClosing(WindowEvent e) { miVentana.dispose(); }

    @Override public void windowOpened(WindowEvent e) {}
    @Override public void windowClosed(WindowEvent e) {}
    @Override public void windowIconified(WindowEvent e) {}
    @Override public void windowDeiconified(WindowEvent e) {}
    @Override public void windowActivated(WindowEvent e) {}
    @Override public void windowDeactivated(WindowEvent e) {}
}


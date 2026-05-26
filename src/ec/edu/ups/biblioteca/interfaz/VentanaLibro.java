/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.biblioteca.interfaz;
import ec.edu.ups.biblioteca.clases.Autor;
import ec.edu.ups.biblioteca.clases.Libro;
import java.awt.*;
import java.awt.event.*;
/**
 *
 * @author Lenovo
 */
public class VentanaLibro implements ActionListener, KeyListener, WindowListener {

    Frame miVentana;
    Panel panelTitulo, panelCampos, panelBotones;

    Label lblTitulo, lblTituloLibro, lblAnio, lblEditorial,
          lblGenero, lblEjemplares, lblAutor;

    TextField txtTituloLibro, txtAnio, txtEditorial,
              txtGenero, txtEjemplares, txtAutor;

    Button btnGuardar, btnLimpiar, btnCerrar;

    EsquemaDeRaton er = new EsquemaDeRaton();

    Libro libro;

    public VentanaLibro() {

        miVentana = new Frame("Registrar Libro");
        miVentana.setSize(420, 420);
        miVentana.setLayout(new BorderLayout());

        // ── Título (FlowLayout) ──────────────────────────
        panelTitulo = new Panel(new FlowLayout(FlowLayout.CENTER));
        lblTitulo = new Label("REGISTRO DE LIBRO");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 14));
        panelTitulo.add(lblTitulo);

        // ── Campos (GridLayout 6 filas, 2 columnas) ──────
        panelCampos = new Panel(new GridLayout(6, 2, 8, 8));

        lblTituloLibro = new Label("Título:");
        lblAnio        = new Label("Año publicación:");
        lblEditorial   = new Label("Editorial:");
        lblGenero      = new Label("Género:");
        lblEjemplares  = new Label("Num. ejemplares:");
        lblAutor       = new Label("Autor:");

        txtTituloLibro = new TextField();
        txtAnio        = new TextField();
        txtEditorial   = new TextField();
        txtGenero      = new TextField();
        txtEjemplares  = new TextField("1");
        txtAutor       = new TextField();

        panelCampos.add(lblTituloLibro); panelCampos.add(txtTituloLibro);
        panelCampos.add(lblAnio);        panelCampos.add(txtAnio);
        panelCampos.add(lblEditorial);   panelCampos.add(txtEditorial);
        panelCampos.add(lblGenero);      panelCampos.add(txtGenero);
        panelCampos.add(lblEjemplares);  panelCampos.add(txtEjemplares);
        panelCampos.add(lblAutor);       panelCampos.add(txtAutor);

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
        txtTituloLibro.addKeyListener(this);
        txtAnio.addKeyListener(this);
        txtEditorial.addKeyListener(this);
        txtGenero.addKeyListener(this);
        txtEjemplares.addKeyListener(this);
        txtAutor.addKeyListener(this);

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
            if (txtTituloLibro.getText().isEmpty() || txtAutor.getText().isEmpty()) {
                System.out.println("Error: título y autor son obligatorios.");
                return;
            }

            int anio = txtAnio.getText().isEmpty() ? 0
                       : Integer.parseInt(txtAnio.getText());
            int ejemplares = txtEjemplares.getText().isEmpty() ? 1
                       : Integer.parseInt(txtEjemplares.getText());

            Autor autor = new Autor(txtAutor.getText(), "", null);

            libro = new Libro(
                txtTituloLibro.getText(),
                anio,
                txtEditorial.getText(),
                txtGenero.getText(),
                ejemplares
            );
            libro.agregarAutor(autor);
            System.out.println("Libro guardado: " + libro.getTitulo());

        } else if (e.getSource() == btnLimpiar) {
            txtTituloLibro.setText("");
            txtAnio.setText("");
            txtEditorial.setText("");
            txtGenero.setText("");
            txtEjemplares.setText("1");
            txtAutor.setText("");
            txtTituloLibro.requestFocus();

        } else if (e.getSource() == btnCerrar) {
            miVentana.dispose();
        }
    }

    // ── KeyListener ──────────────────────────────────────
    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            if      (e.getSource() == txtTituloLibro) txtAnio.requestFocus();
            else if (e.getSource() == txtAnio)        txtEditorial.requestFocus();
            else if (e.getSource() == txtEditorial)   txtGenero.requestFocus();
            else if (e.getSource() == txtGenero)      txtEjemplares.requestFocus();
            else if (e.getSource() == txtEjemplares)  txtAutor.requestFocus();
            else if (e.getSource() == txtAutor)       btnGuardar.requestFocus();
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
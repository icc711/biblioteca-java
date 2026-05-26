/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.biblioteca.interfaz;

import ec.edu.ups.biblioteca.clases.Usuario;
import java.awt.*;
import java.awt.event.*;

/**
 *
 * @author Lenovo
 */
public class VentanaUsuario implements ActionListener, KeyListener, WindowListener {

    Frame miVentana;
    Panel panelTitulo, panelCampos, panelBotones;

    Label lblTitulo, lblNombre, lblCedula, lblCorreo, lblEstado;

    TextField txtNombre, txtCedula, txtCorreo, txtEstado;

    Button btnGuardar, btnLimpiar, btnCerrar;

    EsquemaDeRaton er = new EsquemaDeRaton();

    Usuario usuario;

    public VentanaUsuario() {

        miVentana = new Frame("Registrar Usuario");
        miVentana.setSize(400, 380);
        miVentana.setLayout(new BorderLayout());

        // ── Título (FlowLayout) ──────────────────────────
        panelTitulo = new Panel(new FlowLayout(FlowLayout.CENTER));
        lblTitulo = new Label("REGISTRO DE USUARIO");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 14));
        panelTitulo.add(lblTitulo);

        // ── Campos (GridLayout 4 filas, 2 columnas) ──────
        panelCampos = new Panel(new GridLayout(4, 2, 8, 8));

        lblNombre = new Label("Nombre:");
        lblCedula = new Label("Cédula:");
        lblCorreo = new Label("Correo:");
        lblEstado = new Label("Estado:");

        txtNombre = new TextField();
        txtCedula = new TextField();
        txtCorreo = new TextField();
        txtEstado = new TextField("activo");

        panelCampos.add(lblNombre);
        panelCampos.add(txtNombre);
        panelCampos.add(lblCedula);
        panelCampos.add(txtCedula);
        panelCampos.add(lblCorreo);
        panelCampos.add(txtCorreo);
        panelCampos.add(lblEstado);
        panelCampos.add(txtEstado);

        // ── Botones (FlowLayout) ─────────────────────────
        panelBotones = new Panel(new FlowLayout(FlowLayout.CENTER));

        btnGuardar = new Button("Guardar");
        btnLimpiar = new Button("Limpiar");
        btnCerrar = new Button("Cerrar");

        panelBotones.add(btnGuardar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCerrar);

        // ── ActionListener ───────────────────────────────
        btnGuardar.addActionListener(this);
        btnLimpiar.addActionListener(this);
        btnCerrar.addActionListener(this);

        // ── KeyListener (Enter avanza al siguiente ) 
        txtNombre.addKeyListener(this);
        txtCedula.addKeyListener(this);
        txtCorreo.addKeyListener(this);
        txtEstado.addKeyListener(this);

        // ── EsquemaRaton ─────────────────────────────────
        btnGuardar.addMouseListener(er);
        btnLimpiar.addMouseListener(er);
        btnCerrar.addMouseListener(er);

        // ── WindowListener ───────────────────────────────
        miVentana.addWindowListener(this);

        // ── Armar ventana ────────────────────────────────
        miVentana.add(panelTitulo, BorderLayout.NORTH);
        miVentana.add(panelCampos, BorderLayout.CENTER);
        miVentana.add(panelBotones, BorderLayout.SOUTH);
        miVentana.setLocationRelativeTo(null);
        miVentana.setVisible(true);
    }

    // ── ActionListener ───────────────────────────────────
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnGuardar) {
            // Validar que no estén vacíos
            if (txtNombre.getText().isEmpty() || txtCedula.getText().isEmpty()) {
                System.out.println("Error: nombre y cédula son obligatorios.");
                return;
            }
            // Crear objeto Usuario con los datos de la ventana
            usuario = new Usuario(
                    txtNombre.getText(),
                    txtCedula.getText(),
                    txtCorreo.getText(),
                    txtEstado.getText()
            );
            System.out.println("Usuario guardado: " + usuario.getNombre());

        } else if (e.getSource() == btnLimpiar) {
            txtNombre.setText("");
            txtCedula.setText("");
            txtCorreo.setText("");
            txtEstado.setText("activo");
            txtNombre.requestFocus();

        } else if (e.getSource() == btnCerrar) {
            miVentana.dispose();
        }
    }

    // ── KeyListener (Enter pasa a la siguiente ventana) ──────
    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            if (e.getSource() == txtNombre) {
                txtCedula.requestFocus();
            } else if (e.getSource() == txtCedula) {
                txtCorreo.requestFocus();
            } else if (e.getSource() == txtCorreo) {
                txtEstado.requestFocus();
            } else if (e.getSource() == txtEstado) {
                btnGuardar.requestFocus();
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
    public static void main(String[] args) {
        new VentanaUsuario();
    }

}

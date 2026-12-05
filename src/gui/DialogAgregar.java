package gui;

import logica.PlayList;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DialogAgregar extends JDialog implements ActionListener {
    private PlayList playList;
    private String rutaAudio, rutaImagen;

    private JTextField txtNombre, txtArtista, txtGenero;
    private JLabel lblAudio, lblImagen;
    private JButton btnAudio, btnImagen, btnGuardar, btnCancelar;

    public DialogAgregar(JFrame padre, PlayList playList) {
        super(padre, "Agregar canción", true);
        this.playList = playList;
        rutaAudio = null;
        rutaImagen = null;

        setSize(420, 360);
        setLocationRelativeTo(padre);
        setResizable(false);
        setLayout(null);
        getContentPane().setBackground(VentanaPrincipal.FONDO);

        txtNombre = crearCampo("Nombre:", 20);
        txtArtista = crearCampo("Artista:", 60);
        txtGenero = crearCampo("Género:", 100);

        btnAudio = crearBoton("Elegir .wav", 20, 145);
        lblAudio = crearTexto("Ningún archivo", 145);
        btnImagen = crearBoton("Elegir imagen", 20, 190);
        lblImagen = crearTexto("Ningún archivo", 190);

        btnGuardar = crearBoton("Guardar", 90, 260);
        btnCancelar = crearBoton("Cancelar", 220, 260);
    }

    private JTextField crearCampo(String texto, int y) {
        JLabel lbl = new JLabel(texto);
        lbl.setBounds(20, y, 80, 28);
        lbl.setForeground(VentanaPrincipal.TEXTO);
        add(lbl);
        JTextField campo = new JTextField();
        campo.setBounds(100, y, 280, 28);
        add(campo);
        return campo;
    }

    private JLabel crearTexto(String texto, int y) {
        JLabel lbl = new JLabel(texto);
        lbl.setBounds(160, y, 230, 30);
        lbl.setForeground(VentanaPrincipal.TEXTO);
        add(lbl);
        return lbl;
    }

    private JButton crearBoton(String texto, int x, int y) {
        JButton boton = new JButton(texto);
        boton.setBounds(x, y, 125, 30);
        boton.setBackground(VentanaPrincipal.BOTON);
        boton.setFocusPainted(false);
        boton.addActionListener(this);
        add(boton);
        return boton;
    }

    private String elegirArchivo(String descripcion, String[] extensiones) {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter(descripcion, extensiones));
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            return chooser.getSelectedFile().getAbsolutePath();
        }
        return null;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnAudio) {
            String ruta = elegirArchivo("Audio WAV", new String[]{"wav"});
            if (ruta != null) {
                rutaAudio = ruta;
                lblAudio.setText(new java.io.File(ruta).getName());
            }
        } else if (e.getSource() == btnImagen) {
            String ruta = elegirArchivo("Imágenes", new String[]{"png", "jpg", "jpeg"});
            if (ruta != null) {
                rutaImagen = ruta;
                lblImagen.setText(new java.io.File(ruta).getName());
            }
        } else if (e.getSource() == btnGuardar) {
            try {
                playList.addSaved(txtNombre.getText().trim(), txtArtista.getText().trim(), txtGenero.getText().trim(), rutaAudio, rutaImagen);
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == btnCancelar) {
            dispose();
        }
    }
}
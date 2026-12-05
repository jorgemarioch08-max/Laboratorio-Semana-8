package gui;

import logica.Cancion;

import javax.swing.*;
import java.awt.*;

public class DialogDetalles extends JDialog {

    public DialogDetalles(JFrame padre, Cancion cancion) {
        super(padre, "Detalles", true);
        setSize(560, 330);
        setLocationRelativeTo(padre);
        setResizable(false);
        setLayout(null);
        getContentPane().setBackground(VentanaPrincipal.FONDO);

        JLabel lblImagen = new JLabel(VentanaPrincipal.cargarImagen(cancion.getRutaImagen(), 220));
        lblImagen.setBounds(30, 40, 220, 220);
        add(lblImagen);

        crearTexto("Nombre de la canción: " + cancion.getNombre(), 80);
        crearTexto("Nombre del artista: " + cancion.getArtista(), 120);
        crearTexto("Género musical: " + cancion.getGenero(), 160);
        crearTexto("Duración: " + cancion.getDuracionTxt(), 200);
    }

    private void crearTexto(String texto, int y) {
        JLabel lbl = new JLabel(texto);
        lbl.setBounds(280, y, 260, 25);
        lbl.setFont(new Font("Arial", Font.BOLD, 14));
        lbl.setForeground(VentanaPrincipal.TEXTO);
        add(lbl);
    }
}
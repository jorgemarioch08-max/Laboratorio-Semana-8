package gui;

import logica.Cancion;
import logica.OyenteReproductor;
import logica.PlayList;
import logica.Reproductor;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;

public class VentanaPrincipal extends JFrame implements ActionListener, ListSelectionListener, OyenteReproductor {
    public static final Color FONDO = new Color(0x333333);
    public static final Color PANEL = new Color(0x444444);
    public static final Color BOTON = new Color(0xE0E0E0);
    public static final Color TEXTO = Color.WHITE;

    private PlayList playList;
    private Reproductor reproductor;

    private DefaultTableModel modeloSaved;
    private JTable tablaSaved;
    private JButton btnAdd, btnSelect, btnRemove, btnDetalles;

    private DefaultTableModel modeloRep;
    private JTable tablaRep;
    private JButton btnSelectRep, btnRemoveRep, btnDetallesRep;

    private JLabel lblImagen, lblNombre;
    private JButton btnPlay, btnPause, btnStop;

    public VentanaPrincipal() {
        playList = new PlayList();
        reproductor = new Reproductor(playList);
        reproductor.setOyente(this);

        setTitle("Reproductor de Música");
        setSize(900, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(null);
        getContentPane().setBackground(FONDO);

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.setBounds(20, 20, 420, 440);
        pestanas.setBackground(BOTON);
        add(pestanas);

        modeloSaved = crearModelo();
        tablaSaved = crearTabla(modeloSaved);
        btnAdd = crearBoton("Add");
        btnSelect = crearBoton("Select");
        btnRemove = crearBoton("Remove");
        btnDetalles = crearBoton("Detalles");
        JPanel panelSaved = crearPanelLista(tablaSaved, new JButton[]{btnAdd, btnSelect, btnRemove, btnDetalles});
        pestanas.addTab("Canciones guardadas", panelSaved);

        modeloRep = crearModelo();
        tablaRep = crearTabla(modeloRep);
        btnSelectRep = crearBoton("Select");
        btnRemoveRep = crearBoton("Remove");
        btnDetallesRep = crearBoton("Detalles");
        JPanel panelRep = crearPanelLista(tablaRep, new JButton[]{btnSelectRep, btnRemoveRep, btnDetallesRep});
        pestanas.addTab("Lista de reproducción", panelRep);

        JPanel panelReproductor = new JPanel(null);
        panelReproductor.setBounds(460, 20, 410, 440);
        panelReproductor.setBackground(PANEL);
        add(panelReproductor);

        JLabel lblTitulo = new JLabel("Reproductor", SwingConstants.CENTER);
        lblTitulo.setBounds(0, 15, 410, 30);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setForeground(TEXTO);
        panelReproductor.add(lblTitulo);

        lblImagen = new JLabel();
        lblImagen.setBounds(80, 60, 250, 250);
        panelReproductor.add(lblImagen);

        lblNombre = new JLabel("", SwingConstants.CENTER);
        lblNombre.setBounds(0, 320, 410, 25);
        lblNombre.setFont(new Font("Arial", Font.PLAIN, 16));
        lblNombre.setForeground(TEXTO);
        panelReproductor.add(lblNombre);

        btnPlay = crearBoton("Play");
        btnPause = crearBoton("Pause");
        btnStop = crearBoton("Stop");
        btnPlay.setBounds(40, 370, 100, 35);
        btnPause.setBounds(155, 370, 100, 35);
        btnStop.setBounds(270, 370, 100, 35);
        panelReproductor.add(btnPlay);
        panelReproductor.add(btnPause);
        panelReproductor.add(btnStop);

        actualizarTablas();
        actualizarReproductor();
    }

    private DefaultTableModel crearModelo() {
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"Canción", "Artista"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        return modelo;
    }

    private JTable crearTabla(DefaultTableModel modelo) {
        JTable tabla = new JTable(modelo);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setBackground(PANEL);
        tabla.setForeground(TEXTO);
        tabla.setGridColor(FONDO);
        tabla.setRowHeight(25);
        tabla.setSelectionBackground(new Color(0x666666));
        tabla.setSelectionForeground(TEXTO);
        tabla.getTableHeader().setBackground(FONDO);
        tabla.getTableHeader().setForeground(TEXTO);
        tabla.getTableHeader().setReorderingAllowed(false);
        tabla.getSelectionModel().addListSelectionListener(this);
        return tabla;
    }

    private JButton crearBoton(String texto) {
        JButton boton = new JButton(texto);
        boton.setBackground(BOTON);
        boton.setForeground(Color.BLACK);
        boton.setFocusPainted(false);
        boton.addActionListener(this);
        return boton;
    }

    private JPanel crearPanelLista(JTable tabla, JButton[] botones) {
        JPanel panel = new JPanel(null);
        panel.setBackground(FONDO);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(10, 10, 395, 330);
        scroll.getViewport().setBackground(PANEL);
        scroll.setBorder(BorderFactory.createLineBorder(FONDO));
        scroll.getViewport().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                tabla.clearSelection();
            }
        });
        panel.add(scroll);

        for (int i = 0; i < botones.length; i++) {
            botones[i].setBounds(10 + i * 99, 355, 95, 35);
            panel.add(botones[i]);
        }
        return panel;
    }

    private void actualizarTablas() {
        modeloSaved.setRowCount(0);
        for (int i = 0; i < playList.getTotalSaved(); i++) {
            Cancion c = playList.getSaved(i);
            modeloSaved.addRow(new String[]{c.getNombre(), c.getArtista()});
        }
        modeloRep.setRowCount(0);
        for (int i = 0; i < playList.getTotalReproduccion(); i++) {
            Cancion c = playList.getReproduccion(i);
            modeloRep.addRow(new String[]{c.getNombre(), c.getArtista()});
        }
        actualizarBotones();
    }

    private void actualizarBotones() {
        boolean haySaved = tablaSaved.getSelectedRow() != -1;
        btnAdd.setEnabled(!haySaved);
        btnSelect.setEnabled(haySaved);
        btnRemove.setEnabled(haySaved);
        btnDetalles.setEnabled(haySaved);

        boolean hayRep = tablaRep.getSelectedRow() != -1;
        btnSelectRep.setEnabled(hayRep);
        btnRemoveRep.setEnabled(hayRep);
        btnDetallesRep.setEnabled(hayRep);
    }

    private void actualizarReproductor() {
        Cancion actual = reproductor.getActual();
        if (actual == null) {
            lblImagen.setIcon(cargarImagen(null, 250));
            lblNombre.setText("");
        } else {
            lblImagen.setIcon(cargarImagen(actual.getRutaImagen(), 250));
            lblNombre.setText(actual.getNombre() + " - " + actual.getArtista());
        }
    }

    public static ImageIcon cargarImagen(String ruta, int size) {
        ImageIcon icono;
        if (ruta != null && new File(ruta).exists()) {
            icono = new ImageIcon(ruta);
        } else {
            icono = new ImageIcon(VentanaPrincipal.class.getResource("/recursos/default.png"));
        }
        Image escalada = icono.getImage().getScaledInstance(size, size, Image.SCALE_SMOOTH);
        return new ImageIcon(escalada);
    }

    private void mostrarError(Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object boton = e.getSource();
        int filaSaved = tablaSaved.getSelectedRow();
        int filaRep = tablaRep.getSelectedRow();

        if (boton == btnAdd) {
            new DialogAgregar(this, playList).setVisible(true);
            actualizarTablas();
        } else if (boton == btnSelect) {
            try {
                playList.addToReproduccion(filaSaved);
                tablaSaved.clearSelection();
                actualizarTablas();
            } catch (Exception ex) {
                mostrarError(ex);
            }
        } else if (boton == btnRemove) {
            Cancion eliminada = playList.deleteSaved(filaSaved);
            reproductor.detenerSiEs(eliminada);
            actualizarTablas();
            actualizarReproductor();
        } else if (boton == btnDetalles) {
            new DialogDetalles(this, playList.getSaved(filaSaved)).setVisible(true);
            tablaSaved.clearSelection();
        } else if (boton == btnSelectRep) {
            try {
                reproductor.cargar(playList.getReproduccion(filaRep));
                reproductor.play();
            } catch (Exception ex) {
                mostrarError(ex);
            }
            tablaRep.clearSelection();
            actualizarReproductor();
        } else if (boton == btnRemoveRep) {
            Cancion eliminada = playList.eliminarDeReproduccion(filaRep);
            reproductor.detenerSiEs(eliminada);
            actualizarTablas();
            actualizarReproductor();
        } else if (boton == btnDetallesRep) {
            new DialogDetalles(this, playList.getReproduccion(filaRep)).setVisible(true);
            tablaRep.clearSelection();
        } else if (boton == btnPlay) {
            if (reproductor.getActual() == null) {
                JOptionPane.showMessageDialog(this, "Seleccione una canción de la lista de reproducción.");
            }
            reproductor.play();
        } else if (boton == btnPause) {
            reproductor.pause();
        } else if (boton == btnStop) {
            reproductor.stop();
        }
    }

    @Override
    public void valueChanged(ListSelectionEvent e) {
        actualizarBotones();
    }

    @Override
    public void cancionTerminada() {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    reproductor.siguiente();
                } catch (Exception ex) {
                    mostrarError(ex);
                }
                actualizarReproductor();
            }
        });
    }
}
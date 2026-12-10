package com.mycompany.actividad_poo_6;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class VentanaDelete extends JFrame implements ActionListener {

    private JTextField campoBuscar;
    private DefaultListModel<String> modelo;
    private JList<String> lista;
    private JLabel datoNumero;
    private JButton eliminar, cancelar;
    private final ArrayList<Amigo> amigos = new ArrayList<>();

    public VentanaDelete() {
        inicio();
        cargarAmigos();
        setTitle("Delete");
        setSize(300, 305);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void inicio() {
        getContentPane().setLayout(null);

        agregar(new JLabel("Buscar"), 20, 15, 65);
        campoBuscar = new JTextField();
        agregar(campoBuscar, 95, 15, 170);

        modelo = new DefaultListModel<>();
        lista = new JList<>(modelo);
        lista.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scroll = new JScrollPane(lista);
        scroll.setBounds(95, 45, 170, 130);
        getContentPane().add(scroll);

        lista.addListSelectionListener(e -> mostrarSeleccionado());
        campoBuscar.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { filtrar(); }

            @Override
            public void removeUpdate(DocumentEvent e) { filtrar(); }

            @Override
            public void changedUpdate(DocumentEvent e) { filtrar(); }
        });

        agregar(new JLabel("Numero"), 20, 185, 65);
        datoNumero = new JLabel();
        agregar(datoNumero, 95, 185, 170);

        eliminar = new JButton("Eliminar");
        agregar(eliminar, 20, 225, 115);
        cancelar = new JButton("Cancelar");
        agregar(cancelar, 150, 225, 115);

        eliminar.addActionListener(this);
        cancelar.addActionListener(this);
    }

    private void agregar(JComponent componente, int x, int y, int ancho) {
        componente.setBounds(x, y, ancho, 25);
        getContentPane().add(componente);
    }

    private void cargarAmigos() {
        File archivo = new File("friendsContact.txt");
        if (archivo.exists()) {
            try (RandomAccessFile raf = new RandomAccessFile(archivo, "r")) {
                String linea;
                while ((linea = raf.readLine()) != null) {
                    String[] partes = linea.split("!");
                    amigos.add(new Amigo(partes[0], Long.parseLong(partes[1])));
                }
            } catch (IOException e) {
                mostrarError("No se pudo leer el archivo");
            }
        }
        filtrar();
        eliminar.setEnabled(false);
    }

    private void filtrar() {
        String texto = campoBuscar.getText().trim().toLowerCase();
        lista.clearSelection();
        modelo.clear();
        for (Amigo amigo : amigos) {
            if (amigo.getNombre().toLowerCase().contains(texto)) {
                modelo.addElement(amigo.getNombre());
            }
        }
    }

    private int posicionElegida() {
        for (int i = 0; i < amigos.size(); i++) {
            if (amigos.get(i).getNombre().equals(lista.getSelectedValue())) {
                return i;
            }
        }
        return -1;
    }

    private void mostrarSeleccionado() {
        int posicion = posicionElegida();
        if (posicion >= 0) {
            datoNumero.setText(String.valueOf(amigos.get(posicion).getNumero()));
        } else {
            datoNumero.setText("");
        }
        eliminar.setEnabled(posicion >= 0);
    }

    private void eliminarAmigo() {
        int posicion = posicionElegida();

        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Seguro que quieres eliminar a " + amigos.get(posicion).getNombre() + "?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        amigos.remove(posicion);

        try (RandomAccessFile raf = new RandomAccessFile("friendsContact.txt", "rw")) {
            raf.setLength(0);
            for (Amigo amigo : amigos) {
                raf.writeBytes(amigo.getNombre() + "!" + amigo.getNumero() + System.lineSeparator());
            }
        } catch (IOException e) {
            mostrarError("No se pudo guardar el archivo");
            return;
        }

        JOptionPane.showMessageDialog(this, "El amigo ha sido eliminado", "Mensaje", JOptionPane.INFORMATION_MESSAGE);
        dispose();
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == eliminar) {
            eliminarAmigo();
        }
        if (evento.getSource() == cancelar) {
            dispose();
        }
    }
}

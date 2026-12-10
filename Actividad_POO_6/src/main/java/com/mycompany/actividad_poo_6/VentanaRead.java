package com.mycompany.actividad_poo_6;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class VentanaRead extends JFrame {

    private DefaultTableModel modelo;

    public VentanaRead() {
        inicio();
        cargarAmigos();
        setTitle("Read");
        setSize(360, 300);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void inicio() {
        getContentPane().setLayout(null);

        modelo = new DefaultTableModel(new String[]{"Nombre", "Numero"}, 0);
        JTable tabla = new JTable(modelo);
        tabla.setDefaultEditor(Object.class, null); 
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(15, 15, 315, 230);
        getContentPane().add(scroll);
    }

    private void cargarAmigos() {
        File archivo = new File("friendsContact.txt");
        if (!archivo.exists()) {
            return; 
        }

        try (RandomAccessFile raf = new RandomAccessFile(archivo, "r")) {
            String linea;
            while ((linea = raf.readLine()) != null) {
                String[] partes = linea.split("!");
                Amigo amigo = new Amigo(partes[0], Long.parseLong(partes[1]));
                modelo.addRow(new Object[]{amigo.getNombre(), amigo.getNumero()});
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "No se pudo leer el archivo", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
package com.mycompany.actividad_poo_6;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.io.RandomAccessFile;

public class VentanaCreate extends JFrame implements ActionListener {
    
    private Container Contenedor;
    private JLabel Nombre, Numero;
    private JTextField CampoNombre, CampoNumero;
    private JButton agregar, limpiar;
    
    public VentanaCreate() {
        inicio();
        setTitle("Create");
        setSize(300, 175);
        setLocationRelativeTo(null);
        setResizable(false);
    }
    
    public void inicio() {
        Contenedor = getContentPane();
        Contenedor.setLayout(null);
        
        Nombre = new JLabel();
        Nombre.setText("Nombre");
        Nombre.setBounds(20, 20, 65, 25);
        
        CampoNombre=new JTextField();
        CampoNombre.setBounds(95, 20, 170, 25);
        
        Numero = new JLabel();
        Numero.setText("Numero");
        Numero.setBounds(20, 55, 65, 25);

        CampoNumero = new JTextField();
        CampoNumero.setBounds(95, 55, 170, 25);
        
        agregar=new JButton();
        agregar.setText("Agregar");
        agregar.setBounds(20, 95, 115, 25);
        agregar.addActionListener(this);
        
        limpiar= new JButton();
        limpiar.setText("Borrar");
        limpiar.setBounds(150, 95, 115, 25);
        limpiar.addActionListener(this);
        
        
        Contenedor.add(Nombre);
        Contenedor.add(CampoNombre);
        Contenedor.add(Numero);
        Contenedor.add(CampoNumero);
        Contenedor.add(agregar);
        Contenedor.add(limpiar);
    }
    public void limpiarCampos() {
            CampoNombre.setText("");
            CampoNumero.setText("");
        }
    public void actionPerformed(ActionEvent evento) {
        if(evento.getSource()==agregar) {
            AgregarAmigo();
        }
        if(evento.getSource()==limpiar) {
            limpiarCampos();
        }
    }
    private void AgregarAmigo() {
    String nombre = CampoNombre.getText().trim();
    if (nombre.isEmpty() || nombre.contains("!")) {
        JOptionPane.showMessageDialog(this, "Escribe un nombre válido (sin '!')", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    try {
        long numero = Long.parseLong(CampoNumero.getText().trim());
        Amigo amigo = new Amigo(nombre, numero);
        try (RandomAccessFile raf = new RandomAccessFile("friendsContact.txt", "rw")) {
            String linea;
            while ((linea = raf.readLine()) != null) {
                String[] partes = linea.split("!");
                if (partes[0].equals(nombre) || Long.parseLong(partes[1]) == numero) {
                    JOptionPane.showMessageDialog(this, "Ese nombre o número ya existe", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            raf.writeBytes(amigo.getNombre() + "!" + amigo.getNumero() + System.lineSeparator());
        }

        JOptionPane.showMessageDialog(this, "El amigo ha sido agregado", "Mensaje", JOptionPane.INFORMATION_MESSAGE);
        dispose();
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "El número está vacío o no es válido", "Error", JOptionPane.ERROR_MESSAGE);
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "No se pudo acceder al archivo", "Error", JOptionPane.ERROR_MESSAGE);
    }
}
}
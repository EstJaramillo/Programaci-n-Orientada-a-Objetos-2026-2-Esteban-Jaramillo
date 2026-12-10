
package com.mycompany.actividad_poo_6;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;


public class VentanaPrincipal extends JFrame implements ActionListener{
    
    Container contenedor;
    private JButton crear, leer, actualizar, eliminar, cerrar;

    
    public VentanaPrincipal(){
        inicio();
        setTitle("Amigos");
        setSize(280,270);
        setLocationRelativeTo(null); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false); 
    }
    
    public void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);
        
        crear = new JButton("Crear");
        leer = new JButton("Leer");
        actualizar = new JButton("Actualizar");
        eliminar = new JButton("Borrar");
        cerrar = new JButton("Cerrar");
        
        crear.setBounds(32, 20, 200, 30);
        leer.setBounds(32, 60, 200, 30);
        actualizar.setBounds(32, 100, 200, 30);
        eliminar.setBounds(32, 140, 200, 30);
        cerrar.setBounds(82, 190, 100, 25);
        
        crear.addActionListener(this);
        leer.addActionListener(this);
        actualizar.addActionListener(this);
        eliminar.addActionListener(this);
        cerrar.addActionListener(this);
        
        contenedor.add(cerrar);
        contenedor.add(crear);
        contenedor.add(leer);
        contenedor.add(actualizar);
        contenedor.add(eliminar);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == crear) {
            
            VentanaCreate ventanaC= new VentanaCreate();
            ventanaC.setVisible(true);
            
        }
        if (evento.getSource() == leer) {
            VentanaRead ventanaR = new VentanaRead();
            ventanaR.setVisible(true);
        }
        if (evento.getSource() == actualizar) {
            VentanaUpdate ventanaU = new VentanaUpdate();
            ventanaU.setVisible(true);
        }
        if (evento.getSource() == eliminar) {
            VentanaDelete ventanaD = new VentanaDelete();
            ventanaD.setVisible(true);
        }
        if (evento.getSource() == cerrar) {
            System.exit(0);
        }
    }
    
}

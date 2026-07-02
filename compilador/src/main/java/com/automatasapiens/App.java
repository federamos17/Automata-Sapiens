package com.automatasapiens;

import javax.swing.SwingUtilities;

public class App {
    public static void main( String[] args ){
        // Ejecuta la interfaz gráfica de forma segura en el hilo de Swing
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                InterfaceGrafica ide = new InterfaceGrafica();
                ide.setVisible(true); // Hace visible el Mini IDE
            }
        });
    }
}

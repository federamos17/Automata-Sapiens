package com.automatasapiens;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.StringReader;

import java_cup.runtime.Symbol;

public class InterfaceGrafica extends JFrame {

    // Componentes visuales que vamos a necesitar controlar después
    private JTextArea txtEntrada; // Donde el usuario escribe el código del mate
    private JTextArea txtConsola; // La terminal que simula la salida del compilador
    private JButton btnCompilar; // El botón ejecutor

    public InterfaceGrafica() {
        // 1. Configuración básica de la ventana principal
        setTitle("Mini IDE - Lenguaje Autómata-Sapiens");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centra la ventana en la pantalla
        setLayout(new BorderLayout(10, 10)); // Margen entre componentes

        // 2. Panel Superior: Botones de control
        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnCompilar = new JButton("Compilar Código");
        panelSuperior.add(btnCompilar);
        add(panelSuperior, BorderLayout.NORTH);

        // 3. Panel Central: Área de edición de código (Input)
        txtEntrada = new JTextArea();
        txtEntrada.setFont(new Font("Consolas", Font.PLAIN, 14)); // Tipografía de programador
        txtEntrada.setTabSize(4);
        JScrollPane scrollEntrada = new JScrollPane(txtEntrada);
        scrollEntrada.setBorder(BorderFactory.createTitledBorder("Editor de Código Fuente"));

        // 4. Panel Inferior: Consola de salida (Output)
        txtConsola = new JTextArea(12, 1); // 12 líneas de alto fijas para la terminal
        txtConsola.setFont(new Font("Consolas", Font.PLAIN, 12));
        txtConsola.setBackground(new Color(30, 30, 30)); // Fondo oscuro tipo consola
        txtConsola.setForeground(Color.GREEN); // Letras verdes clásicas
        txtConsola.setEditable(false); // El usuario no escribe acá, solo lee
        JScrollPane scrollConsola = new JScrollPane(txtConsola);
        scrollConsola.setBorder(BorderFactory.createTitledBorder("Consola del Compilador"));

        // 5. Distribución en el contenedor principal
        add(scrollEntrada, BorderLayout.CENTER);
        add(scrollConsola, BorderLayout.SOUTH);

        // 6. Evento del botón (Por ahora solo avisa que hace clic)
        btnCompilar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ejecutarCompilacion();
            }
        });
    }

    private void ejecutarCompilacion() {
        txtConsola.setText(""); // Limpia la consola anterior
        txtConsola.append("--- INICIANDO ANÁLISIS DEL PROGRAMA ---\n");

        // Capturamos lo que el usuario escribió en la pantalla
        String codigoFuente = txtEntrada.getText();

        if (codigoFuente.trim().isEmpty()) {
            txtConsola.append("ERROR: El editor está vacío. Escribí código antes de compilar.\n");
            return;
        }

        // PASADA 1: ANÁLISIS LÉXICO (Mapeo de Tokens)
        txtConsola.append("\n[1] Ejecutando escáner léxico...\n");
        java.io.StringReader lector = new java.io.StringReader(codigoFuente);
        AnalizadorLexico lexer = new AnalizadorLexico(lector);

        try {
            Symbol token;
            int contadorTokens = 0;

            // El bucle le pide tokens al lexer automático hasta llegar al fin de archivo
            while ((token = lexer.next_token()) != null && token.sym != sym.EOF) {
                contadorTokens++;

                String nombreToken = sym.terminalNames[token.sym];
                String lexema = (token.value != null) ? token.value.toString() : nombreToken;

                // Imprimimos el resultado formateado en la terminal verde
                txtConsola.append(String.format("Token [%02d]: %-15s | Lexema: '%s'\n",
                        contadorTokens, nombreToken, lexema));
            }

            txtConsola.append("\n>>> Análisis Léxico Exitoso. Total tokens: " + contadorTokens + "\n");

        } catch (Exception ex) {
            // Si el usuario tipea algo que no está en nuestras expresiones regulares, salta acá
            txtConsola.append("\n>>> " + ex.getMessage() + "\n");
            txtConsola.append(">>> ANÁLISIS ABORTADO POR ERROR LÉXICO.\n");
            return; // Frenamos si el lexer encuentra un carácter inválido
        }

        // PASADA 2: ANÁLISIS SINTÁCTICO (Validación de Reglas)
        txtConsola.append("\n[2] Iniciando validador sintáctico (Parser)...\n");

        // Reiniciamos un lector nuevo con el código para dárselo al Parser
        StringReader lectorParser = new StringReader(codigoFuente);
        AnalizadorLexico lexerParaParser = new AnalizadorLexico(lectorParser);
        parser sintactico = new parser(lexerParaParser);

        try {
            // Ejecutamos el análisis sintáctico real del árbol de derivación
            sintactico.parse();

            // Si la línea de arriba no tira ninguna excepción, el código es 100% legal
            txtConsola.append("\n==================================================\n");
            txtConsola.append("¡ANÁLISIS SINTÁCTICO EXITOSO!\n");
            txtConsola.append("El programa respeta la gramática formal de Autómata-Sapiens.\n");
            txtConsola.append("==================================================\n");

        } catch (Exception ex) {
            // Java CUP tira una excepción automáticamente si el orden de los tokens viola las reglas
            txtConsola.append("\nERROR SINTÁCTICO DETECTADO\n");
            txtConsola.append("Estructura de sentencia inválida o mal formada.\n");
            txtConsola.append("Detalle: " + sintactico.getDetalleError() + "\n");
            txtConsola.append(">>> ANÁLISIS SINTÁCTICO FALLIDO.\n");
        }

    }
}
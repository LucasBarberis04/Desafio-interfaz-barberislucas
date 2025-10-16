/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio.pkg10;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class Ejercicio10 extends JFrame {
    private JDesktopPane desktop;
    private JLabel coordenadasLabel;
    private JLabel teclaLabel;
    private int ventanaCount = 1;
    private Random random = new Random();
    
    public Ejercicio10() {
        // Configuración básica de la ventana
        setTitle("Ejercicio 10 - Swing Components");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Corrección: permite cerrar la ventana
        setSize(900, 600);
        setLocationRelativeTo(null);
        
        // Aplicar estética mejorada
        aplicarEstetica();
        
        // Crear componentes principales
        crearMenu();
        crearDesktop();
        crearBarraEstado();
        crearAreaTexto();
        crearBotonNuevaVentana();
        
        // Configurar eventos
        configurarEventosMouse();
        
        setVisible(true);
    }
    
    private void aplicarEstetica() {
        try {
            // Usar el look and feel del sistema
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            
            // Colores para una estética moderna
            Color colorFondo = new Color(240, 245, 255);
            Color colorPrimario = new Color(70, 130, 180);
            Color colorSecundario = new Color(100, 149, 237);
            
            // Personalizar colores de componentes
            UIManager.put("Panel.background", colorFondo);
            UIManager.put("Button.background", colorPrimario);
            UIManager.put("Button.foreground", Color.WHITE);
            UIManager.put("Button.focus", colorSecundario);
            UIManager.put("Label.foreground", new Color(50, 50, 50));
            UIManager.put("TextField.background", Color.WHITE);
            UIManager.put("TextArea.background", Color.WHITE);
            UIManager.put("MenuBar.background", colorPrimario);
            UIManager.put("Menu.background", colorPrimario);
            UIManager.put("Menu.foreground", Color.WHITE);
            UIManager.put("MenuItem.background", colorSecundario);
            UIManager.put("MenuItem.foreground", Color.WHITE);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void crearMenu() {
        JMenuBar menuBar = new JMenuBar();
        
        // Menú Archivo - Ejercicio 1
        JMenu menuArchivo = new JMenu("Archivo");
        menuArchivo.setMnemonic(KeyEvent.VK_A); // Atajo Alt+A
        
        JMenuItem itemNuevo = new JMenuItem("Nuevo", KeyEvent.VK_N);
        itemNuevo.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, InputEvent.CTRL_DOWN_MASK));
        
        JMenuItem itemGuardar = new JMenuItem("Guardar", KeyEvent.VK_G);
        itemGuardar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_G, InputEvent.CTRL_DOWN_MASK));
        
        JMenuItem itemSalir = new JMenuItem("Salir", KeyEvent.VK_S);
        itemSalir.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F4, InputEvent.ALT_DOWN_MASK));
        
        // Acción para Salir - Ejercicio 1
        itemSalir.addActionListener(e -> confirmarSalida());
        
        menuArchivo.add(itemNuevo);
        menuArchivo.add(itemGuardar);
        menuArchivo.addSeparator();
        menuArchivo.add(itemSalir);
        
        menuBar.add(menuArchivo);
        setJMenuBar(menuBar);
    }
    
    private void crearDesktop() {
        desktop = new JDesktopPane();
        desktop.setBackground(new Color(230, 240, 255));
        
        // Mejorar la visualización de los internal frames
        desktop.setDragMode(JDesktopPane.OUTLINE_DRAG_MODE);
        
        add(desktop, BorderLayout.CENTER);
    }
    
    private void crearBarraEstado() {
        JPanel barraEstado = new JPanel(new BorderLayout());
        barraEstado.setBackground(new Color(70, 130, 180));
        barraEstado.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(50, 100, 150)),
            BorderFactory.createEmptyBorder(3, 5, 3, 5)
        ));
        
        // Label para coordenadas - Ejercicio 3
        coordenadasLabel = new JLabel("Coordenadas: (0, 0)");
        coordenadasLabel.setForeground(Color.WHITE);
        coordenadasLabel.setFont(new Font("Arial", Font.BOLD, 12));
        
        // Label para teclas presionadas - Ejercicio 5
        teclaLabel = new JLabel("Tecla: ");
        teclaLabel.setForeground(Color.WHITE);
        teclaLabel.setFont(new Font("Arial", Font.BOLD, 12));
        
        barraEstado.add(coordenadasLabel, BorderLayout.WEST);
        barraEstado.add(teclaLabel, BorderLayout.EAST);
        
        add(barraEstado, BorderLayout.SOUTH);
    }
    
    private void crearAreaTexto() {
        // Crear un JInternalFrame para el área de texto
        JInternalFrame internalFrame = new JInternalFrame("Editor de Texto", true, true, true, true);
        internalFrame.setBounds(50, 50, 400, 300);
        internalFrame.setFrameIcon(new ImageIcon()); // Icono vacío por simplicidad
        
        // Estilizar el internal frame
        internalFrame.setBackground(Color.WHITE);
        
        // Crear área de texto
        JTextArea textArea = new JTextArea();
        textArea.setText("Escribe aquí tu texto...\nHaz clic derecho para ver el menú contextual.");
        textArea.setFont(new Font("Arial", Font.PLAIN, 14));
        textArea.setMargin(new Insets(10, 10, 10, 10));
        
        // Crear menú contextual - Ejercicio 2
        JPopupMenu popupMenu = new JPopupMenu();
        
        JMenuItem copiarItem = new JMenuItem("Copiar");
        copiarItem.setIcon(UIManager.getIcon("FileView.fileIcon"));
        
        JMenuItem cortarItem = new JMenuItem("Cortar");
        cortarItem.setIcon(UIManager.getIcon("FileView.directoryIcon"));
        
        JMenuItem pegarItem = new JMenuItem("Pegar");
        pegarItem.setIcon(UIManager.getIcon("FileView.floppyDriveIcon"));
        
        // Agregar funcionalidad básica a los items del menú contextual
        copiarItem.addActionListener(e -> textArea.copy());
        cortarItem.addActionListener(e -> textArea.cut());
        pegarItem.addActionListener(e -> textArea.paste());
        
        popupMenu.add(copiarItem);
        popupMenu.add(cortarItem);
        popupMenu.add(pegarItem);
        
        // Asignar el menú contextual al área de texto
        textArea.setComponentPopupMenu(popupMenu);
        
        // Agregar área de texto con scroll
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        internalFrame.add(scrollPane);
        
        // Hacer visible el internal frame
        internalFrame.setVisible(true);
        desktop.add(internalFrame);
        
        // Intentar seleccionar el internal frame
        try {
            internalFrame.setSelected(true);
        } catch (java.beans.PropertyVetoException e) {
            e.printStackTrace();
        }
    }
    
    private void crearBotonNuevaVentana() {
        JPanel panelBoton = new JPanel();
        panelBoton.setBackground(new Color(240, 245, 255));
        panelBoton.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JButton botonNuevaVentana = new JButton("Nueva Ventana Interna");
        botonNuevaVentana.setFont(new Font("Arial", Font.BOLD, 14));
        botonNuevaVentana.setPreferredSize(new Dimension(200, 40));
        
        // Mejorar la apariencia del botón
        botonNuevaVentana.setFocusPainted(false);
        botonNuevaVentana.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(50, 100, 150), 2),
            BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        
        // Ejercicio 4 - Crear nuevas ventanas internas
        botonNuevaVentana.addActionListener(e -> crearVentanaInterna());
        
        panelBoton.add(botonNuevaVentana);
        add(panelBoton, BorderLayout.NORTH);
    }
    
    private void crearVentanaInterna() {
        JInternalFrame internalFrame = new JInternalFrame(
            "Ventana #" + ventanaCount++, true, true, true, true);
        
        // Posición y tamaño aleatorios pero dentro de límites razonables
        int x = 50 + random.nextInt(400);
        int y = 50 + random.nextInt(300);
        internalFrame.setBounds(x, y, 300, 200);
        
        // Estilizar la ventana interna
        internalFrame.setBackground(Color.WHITE);
        
        // Crear contenido para la ventana interna
        JPanel contenido = new JPanel(new BorderLayout());
        contenido.setBackground(Color.WHITE);
        contenido.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel etiqueta = new JLabel("Ventana Interna #" + (ventanaCount-1), SwingConstants.CENTER);
        etiqueta.setFont(new Font("Arial", Font.BOLD, 16));
        etiqueta.setForeground(new Color(70, 130, 180));
        
        // Campo de texto para detectar teclas - Ejercicio 5
        JTextField campoTexto = new JTextField();
        campoTexto.setFont(new Font("Arial", Font.PLAIN, 14));
        campoTexto.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(150, 150, 150)), 
            "Escribe aquí - Detector de teclas"
        ));
        
        campoTexto.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                teclaLabel.setText("Tecla presionada: '" + e.getKeyChar() + "'");
            }
        });
        
        contenido.add(etiqueta, BorderLayout.CENTER);
        contenido.add(campoTexto, BorderLayout.SOUTH);
        
        internalFrame.add(contenido);
        internalFrame.setVisible(true);
        desktop.add(internalFrame);
        
        // Intentar seleccionar la nueva ventana
        try {
            internalFrame.setSelected(true);
        } catch (java.beans.PropertyVetoException e) {
            e.printStackTrace();
        }
    }
    
    private void configurarEventosMouse() {
        // Ejercicio 3 - Detectar clics y mostrar coordenadas
        MouseAdapter mouseAdapter = new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                coordenadasLabel.setText(String.format("Coordenadas: (%d, %d)", e.getX(), e.getY()));
            }
        };
        
        // Agregar el listener a varios componentes para capturar clics en diferentes áreas
        desktop.addMouseListener(mouseAdapter);
        getContentPane().addMouseListener(mouseAdapter);
    }
    
    private void confirmarSalida() {
        int opcion = JOptionPane.showConfirmDialog(
            this,
            "¿Estás seguro de que quieres salir de la aplicación?",
            "Confirmar salida",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
            
        if (opcion == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Ejercicio10();
        });
    }
}
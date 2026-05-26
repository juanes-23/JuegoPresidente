import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class VentanaJuego extends JFrame {

    private Juego juego;

    private JPanel panelMenu;
    private JPanel panelSeleccion;
    private JPanel panelJuego;

    private JTextField txtPais;
private JTextField txtPresidente;

    private JLabel lblTitulo;
    private JLabel lblTurno;

    private JTextArea txtDescripcion;

    private JButton btn1;
    private JButton btn2;
    private JButton btn3;

    public VentanaJuego(Juego juego) {

        this.juego = juego;

        setTitle("SIMULADOR PRESIDENCIAL");

        setSize(1400, 800);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setResizable(false);

        construirInterfaz();

        setVisible(true);

    }

    public void construirInterfaz() {

        // =================================================
        // MENU PRINCIPAL
        // =================================================

        panelMenu =
                new FondoPanel(
                        "imagenes/Menu.png"
                );

        panelMenu.setLayout(null);

        JPanel panelBotonesMenu =
                new JPanel();

        panelBotonesMenu.setOpaque(false);

        panelBotonesMenu.setLayout(
                new GridLayout(
                        5,
                        1,
                        5,
                        10
                )
        );

        panelBotonesMenu.setBounds(
                40,
                420,
                420,
                260
        );

        JButton btnNueva =
                crearBotonMenu(
                        "NUEVA PARTIDA"
                );

        JButton btnCargar =
                crearBotonMenu(
                        "CARGAR PARTIDA"
                );

        JButton btnOpciones =
                crearBotonMenu(
                        "OPCIONES"
                );

        JButton btnCreditos =
                crearBotonMenu(
                        "CRÉDITOS"
                );

        JButton btnSalir =
                crearBotonMenu(
                        "SALIR"
                );

        panelBotonesMenu.add(btnNueva);
        panelBotonesMenu.add(btnCargar);
        panelBotonesMenu.add(btnOpciones);
        panelBotonesMenu.add(btnCreditos);
        panelBotonesMenu.add(btnSalir);

        panelMenu.add(panelBotonesMenu);

        // =================================================
        // PANEL SELECCION
        // =================================================

        panelSeleccion =
                new FondoPanel(
                        "imagenes/Seleccion.png"
                );

        panelSeleccion.setLayout(null);

        JLabel tituloSeleccion =
                new JLabel(
                        "."
                );

        tituloSeleccion.setBounds(
                470,
                30,
                500,
                60
        );

        tituloSeleccion.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        42
                )
        );

        panelSeleccion.add(
                tituloSeleccion
        );

        // =================================================
// NOMBRE DEL PAÍS
// =================================================

JLabel lblPais =
        new JLabel(
                "NOMBRE DEL PAÍS"
        );

lblPais.setBounds(
        100,
        180,
        400,
        40
);

lblPais.setForeground(
        Color.WHITE
);

lblPais.setFont(
        new Font(
                "Arial",
                Font.BOLD,
                28
        )
);

panelSeleccion.add(lblPais);

txtPais =
        new JTextField();

txtPais.setBounds(
        100,
        240,
        400,
        50
);

txtPais.setFont(
        new Font(
                "Arial",
                Font.BOLD,
                24
        )
);

panelSeleccion.add(txtPais);

// =================================================
// NOMBRE PRESIDENTE
// =================================================

JLabel lblPresidente =
        new JLabel(
                "NOMBRE DEL PRESIDENTE"
        );

lblPresidente.setBounds(
        100,
        340,
        500,
        40
);

lblPresidente.setForeground(
        Color.WHITE
);

lblPresidente.setFont(
        new Font(
                "Arial",
                Font.BOLD,
                28
        )
);

panelSeleccion.add(lblPresidente);

txtPresidente =
        new JTextField();

txtPresidente.setBounds(
        100,
        400,
        400,
        50
);

txtPresidente.setFont(
        new Font(
                "Arial",
                Font.BOLD,
                24
        )
);

panelSeleccion.add(txtPresidente);

        JButton btnComenzar =
                crearBotonJuego(
                        "INICIAR PARTIDA"
                );

        btnComenzar.setBounds(
                500,
                650,
                350,
                60
        );

        panelSeleccion.add(
                btnComenzar
        );

        // =================================================
        // PANEL JUEGO
        // =================================================

        panelJuego =
                new FondoPanel(
                        "imagenes/FondoJuego.png"
                );

        panelJuego.setLayout(
                new BorderLayout()
        );

        lblTitulo =
                new JLabel(
                        "EVENTO",
                        SwingConstants.CENTER
                );

        lblTitulo.setForeground(
                Color.WHITE
        );

        lblTitulo.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        34
                )
        );

        lblTurno =
                new JLabel(
                        "MES 1",
                        SwingConstants.CENTER
                );

        lblTurno.setForeground(
                Color.WHITE
        );

        lblTurno.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        22
                )
        );

        JPanel panelSuperior =
        new JPanel(
                new GridLayout(2,1)
        );

panelSuperior.setBorder(
        BorderFactory.createEmptyBorder(
                70,
                0,
                0,
                0
        )
);

        panelSuperior.setOpaque(false);

        panelSuperior.add(lblTitulo);
        panelSuperior.add(lblTurno);

        panelJuego.add(
                panelSuperior,
                BorderLayout.NORTH
        );

        txtDescripcion =
        new JTextArea();

        txtDescripcion.setEditable(false);

        txtDescripcion.setLineWrap(true);

        txtDescripcion.setWrapStyleWord(true);

        txtDescripcion.setOpaque(false);

        txtDescripcion.setBackground(
                new Color(
                        0,
                        0,
                        0,
                        0
                )
        );

        txtDescripcion.setForeground(
                Color.WHITE
        );

        txtDescripcion.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );

        txtDescripcion.setMargin(
                new Insets(
                        20,
                        20,
                        20,
                        20
                )
        );

        JScrollPane scroll =
                new JScrollPane(
                        txtDescripcion
                );

        scroll.setOpaque(false);

        scroll.getViewport().setOpaque(false);

        scroll.setBorder(null);

        scroll.setBackground(
                new Color(
                        0,
                        0,
                        0,
                        0
                )
        );

        scroll.getViewport().setBackground(
                new Color(
                        0,
                        0,
                        0,
                        0
                )
        );

        scroll.setOpaque(false);

        scroll.getViewport()
                .setOpaque(false);

        scroll.setBorder(null);

        scroll.setPreferredSize(
        new Dimension(
                1000,
                400
        )
        );

        txtDescripcion.setMargin(
        new Insets(
                40,
                40,
                40,
                40
        )
);

        panelJuego.add(
                scroll,
                BorderLayout.CENTER
        );

        JPanel panelBotones =
                new JPanel();

        panelBotones.setOpaque(false);

        panelBotones.setLayout(
                new GridLayout(
                        1,
                        3,
                        20,
                        20
                )
        );

        panelBotones.setBorder(
        BorderFactory.createEmptyBorder(
                0,
                20,
                60,
                20
        )
);

        btn1 =
                crearBotonJuego(
                        "OPCIÓN 1"
                );

        btn2 =
                crearBotonJuego(
                        "OPCIÓN 2"
                );

        btn3 =
                crearBotonJuego(
                        "OPCIÓN 3"
                );

        panelBotones.add(btn1);
        panelBotones.add(btn2);
        panelBotones.add(btn3);

        panelJuego.add(
                panelBotones,
                BorderLayout.SOUTH
        );

        // =================================================
        // ACCIONES
        // =================================================

        btnNueva.addActionListener(e -> {

            setContentPane(panelSeleccion);

            revalidate();

            repaint();

        });

        btnComenzar.addActionListener(e -> {

            String pais =
        txtPais.getText();

String presidente =
        txtPresidente.getText();

            setContentPane(panelJuego);

            revalidate();

            repaint();

            juego.iniciarPartida(
                    pais,
                    presidente
            );

        });

        btnSalir.addActionListener(e -> {

            System.exit(0);

        });

        btn1.addActionListener(e ->
                juego.elegirOpcion(0)
        );

        btn2.addActionListener(e ->
                juego.elegirOpcion(1)
        );

        btn3.addActionListener(e ->
                juego.elegirOpcion(2)
        );

        setContentPane(panelMenu);

    }

    public JButton crearBotonMenu(
            String texto
    ) {

        JButton boton =
                new JButton(texto);

        boton.setFocusPainted(false);

        boton.setContentAreaFilled(false);

        boton.setBorderPainted(false);

        boton.setForeground(
                new Color(
                        230,
                        230,
                        230
                )
        );

        boton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        34
                )
        );

        boton.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        boton.setHorizontalAlignment(
                SwingConstants.LEFT
        );

        boton.addMouseListener(
                new MouseAdapter() {

                    public void mouseEntered(
                            MouseEvent evt
                    ) {

                        boton.setForeground(
                                Color.CYAN
                        );

                        boton.setFont(
                                new Font(
                                        "Arial",
                                        Font.BOLD,
                                        38
                                )
                        );

                        boton.setText(
                                "▶ " + texto
                        );

                    }

                    public void mouseExited(
                            MouseEvent evt
                    ) {

                        boton.setForeground(
                                new Color(
                                        230,
                                        230,
                                        230
                                )
                        );

                        boton.setFont(
                                new Font(
                                        "Arial",
                                        Font.BOLD,
                                        34
                                )
                        );

                        boton.setText(texto);

                    }

                }
        );

        return boton;

    }

    public JButton crearBotonJuego(
            String texto
    ) {

        JButton boton =
                new JButton(texto);

        boton.setFocusPainted(false);

        boton.setBackground(
                new Color(
                        20,
                        20,
                        20
                )
        );

        boton.setForeground(
                Color.WHITE
        );

        boton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        22
                )
        );

        boton.setBorder(
                BorderFactory.createLineBorder(
                        Color.CYAN,
                        2
                )
        );

        return boton;

    }

    public void actualizarDatos(
            Pais pais,
            int mes
    ) {

        lblTurno.setText(
        "MES " + mes
        + " | Dinero: " + pais.dinero
        + " | Popularidad: " + pais.popularidad
        + " | Ambiente: " + pais.bienestarAmbiental
        + " | Población: " + pais.bienestarPoblacion
        + " | Militar: " + pais.poderMilitar
        );

    }

    public void mostrarEvento(
        Evento evento
) {

    if(evento == null) {

        System.out.println(
                "Evento NULL"
        );

        return;

    }

    System.out.println(
            "Mostrando evento: "
            + evento.titulo
    );

    lblTitulo.setText(
            evento.titulo
    );

    txtDescripcion.setText(
            evento.descripcion
    );

    btn1.setVisible(false);
    btn2.setVisible(false);
    btn3.setVisible(false);

    if(evento.opciones.length > 0) {

        btn1.setText(
                evento.opciones[0]
        );

        btn1.setVisible(true);

    }

    if(evento.opciones.length > 1) {

        btn2.setText(
                evento.opciones[1]
        );

        btn2.setVisible(true);

    }

    if(evento.opciones.length > 2) {

        btn3.setText(
                evento.opciones[2]
        );

        btn3.setVisible(true);

    }

    repaint();

    revalidate();

}

public void mostrarMensaje(String mensaje) {

    JOptionPane.showMessageDialog(
            this,
            mensaje
    );

    // VOLVER AL MENU

    setContentPane(panelMenu);

    revalidate();

    repaint();

}
        
}
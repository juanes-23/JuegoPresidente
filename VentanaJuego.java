import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class VentanaJuego extends JFrame {

    private Juego juego;

    private JPanel panelMenu;
    private JPanel panelSeleccion;
    private JPanel panelJuego;

    public JComboBox<String> selectorPais;

    public String presidenteSeleccionado =
            "Gustavo Petro";

    private JLabel lblTitulo;
    private JLabel lblTurno;
    private JLabel lblInfoPais;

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
                        "NUEVA PARTIDA"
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

        JLabel lblPais =
                new JLabel(
                        "SELECCIONA UN PAÍS"
                );

        lblPais.setBounds(
                100,
                140,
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

        panelSeleccion.add(
                lblPais
        );

        String[] paises = {
                "Colombia",
                "Estados Unidos",
                "Brasil",
                "Japón"
        };

        selectorPais =
                new JComboBox<>(paises);

        selectorPais.setBounds(
                100,
                200,
                350,
                50
        );

        selectorPais.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        22
                )
        );

        panelSeleccion.add(
                selectorPais
        );

        // =================================================
        // INFO PAIS
        // =================================================

        lblInfoPais =
                new JLabel();

        lblInfoPais.setBounds(
                100,
                300,
                450,
                250
        );

        lblInfoPais.setForeground(
                Color.WHITE
        );

        lblInfoPais.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        22
                )
        );

        panelSeleccion.add(
                lblInfoPais
        );

        actualizarSeleccion();

        selectorPais.addActionListener(e -> {

            actualizarSeleccion();

        });

        // =================================================
        // TITULO PRESIDENTES
        // =================================================

        JLabel lblPresidente =
                new JLabel(
                        "SELECCIONA PRESIDENTE"
                );

        lblPresidente.setBounds(
                760,
                100,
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

        panelSeleccion.add(
                lblPresidente
        );

        // =================================================
        // PANEL PRESIDENTES
        // =================================================

        JPanel panelPresidentes =
                new JPanel();

        panelPresidentes.setLayout(
                new GridLayout(
                        2,
                        2,
                        25,
                        25
                )
        );

        panelPresidentes.setOpaque(false);

        panelPresidentes.setBounds(
                650,
                160,
                600,
                420
        );

        panelSeleccion.add(
                panelPresidentes
        );

        JButton btnPetro =
                crearTarjetaPresidente(
                        "GUSTAVO PETRO",
                        "Economía +5\nAmbiente +15\nPopularidad +10"
                );

        JButton btnTrump =
                crearTarjetaPresidente(
                        "DONALD TRUMP",
                        "Economía +20\nMilitar +15\nAmbiente -20"
                );

        JButton btnLula =
                crearTarjetaPresidente(
                        "LULA DA SILVA",
                        "Popularidad +20\nAmbiente +10"
                );

        JButton btnBolivar =
                crearTarjetaPresidente(
                        "SIMÓN BOLÍVAR",
                        "Militar +25\nEconomía -10"
                );

        panelPresidentes.add(btnPetro);
        panelPresidentes.add(btnTrump);
        panelPresidentes.add(btnLula);
        panelPresidentes.add(btnBolivar);

        // =================================================
        // VALIDACION PRESIDENTES
        // =================================================

        btnPetro.addActionListener(e -> {

            String pais =
                    selectorPais
                            .getSelectedItem()
                            .toString();

            if(pais.equals("Colombia")) {

                presidenteSeleccionado =
                        "Gustavo Petro";

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "Petro solo pertenece a Colombia"
                );

            }

        });

        btnTrump.addActionListener(e -> {

            String pais =
                    selectorPais
                            .getSelectedItem()
                            .toString();

            if(pais.equals("Estados Unidos")) {

                presidenteSeleccionado =
                        "Donald Trump";

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "Trump solo pertenece a Estados Unidos"
                );

            }

        });

        btnLula.addActionListener(e -> {

            String pais =
                    selectorPais
                            .getSelectedItem()
                            .toString();

            if(pais.equals("Brasil")) {

                presidenteSeleccionado =
                        "Lula Da Silva";

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "Lula solo pertenece a Brasil"
                );

            }

        });

        btnBolivar.addActionListener(e -> {

            String pais =
                    selectorPais
                            .getSelectedItem()
                            .toString();

            if(pais.equals("Colombia")) {

                presidenteSeleccionado =
                        "Simón Bolívar";

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "Bolívar no pertenece a este país"
                );

            }

        });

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
                    selectorPais
                            .getSelectedItem()
                            .toString();

            String presidente =
                    presidenteSeleccionado;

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

    public void actualizarSeleccion() {

        String pais =
                selectorPais
                        .getSelectedItem()
                        .toString();

        String info = "";

        if(pais.equals("Colombia")) {

            info =
                    "<html>"
                    + "Economía: Media<br>"
                    + "Militar: Media<br>"
                    + "Ambiente: Alto<br>"
                    + "Dificultad: Difícil"
                    + "</html>";

        }

        if(pais.equals("Estados Unidos")) {

            info =
                    "<html>"
                    + "Economía: Muy Alta<br>"
                    + "Militar: Muy Alto<br>"
                    + "Ambiente: Medio<br>"
                    + "Dificultad: Fácil"
                    + "</html>";

        }

        if(pais.equals("Brasil")) {

            info =
                    "<html>"
                    + "Economía: Alta<br>"
                    + "Militar: Medio<br>"
                    + "Ambiente: Muy Alto<br>"
                    + "Dificultad: Media"
                    + "</html>";

        }

        if(pais.equals("Japón")) {

            info =
                    "<html>"
                    + "Economía: Muy Alta<br>"
                    + "Militar: Bajo<br>"
                    + "Ambiente: Alto<br>"
                    + "Dificultad: Difícil"
                    + "</html>";

        }

        lblInfoPais.setText(info);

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

    public JButton crearTarjetaPresidente(
            String nombre,
            String stats
    ) {

        JButton boton =
                new JButton(
                        "<html><center>"
                        + "<h2>"
                        + nombre
                        + "</h2>"
                        + "<br>"
                        + stats.replace("\n","<br>")
                        + "</center></html>"
                );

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
                        16
                )
        );

        boton.setBorder(
                BorderFactory.createLineBorder(
                        Color.CYAN,
                        3
                )
        );

        boton.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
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
import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.Random;

public class Juego {

    Pais pais = new Pais();

    ArrayList<Evento> eventos = new ArrayList<>();

    Random random = new Random();

    int mes = 1;

    public void iniciar() {

        pais.presidente = JOptionPane.showInputDialog(
                "Ingrese el nombre del presidente:"
        );

        pais.nombrePais = JOptionPane.showInputDialog(
                "Ingrese el nombre del país:"
        );

        JOptionPane.showMessageDialog(
                null,
                "Bienvenido presidente " + pais.presidente +
                        "\nSu misión será gobernar " + pais.nombrePais +
                        " durante 4 años."
        );

        crearEventos();

        cicloJuego();

    }

    public void cicloJuego() {

        while (mes <= 48) {

            mostrarEstadisticas();

            Evento eventoActual = obtenerEvento();

            int decision = JOptionPane.showOptionDialog(

                    null,

                    eventoActual.titulo +
                            "\n\n" +
                            eventoActual.descripcion,

                    "MES " + mes,

                    JOptionPane.DEFAULT_OPTION,

                    JOptionPane.INFORMATION_MESSAGE,

                    null,

                    eventoActual.opciones,

                    eventoActual.opciones[0]

            );

            aplicarConsecuencias(eventoActual, decision);

            verificarDerrota();

            mes++;

        }

        mostrarFinal();

    }

    public void mostrarEstadisticas() {

        JOptionPane.showMessageDialog(
                null,
                "MES: " + mes +
                        "\n\nBienestar ambiental: " + pais.bienestarAmbiental +
                        "\nBienestar población: " + pais.bienestarPoblacion +
                        "\nPoder militar: " + pais.poderMilitar +
                        "\nDinero: " + pais.dinero
        );

    }

    public void crearEventos() {

        eventos.add(new Evento(

                "CRISIS ECONÓMICA",

                "La inflación ha aumentado rápidamente y los ciudadanos comienzan a protestar.",

                new String[]{
                        "Aumentar impuestos",
                        "Pedir préstamos internacionales",
                        "Ignorar temporalmente"
                },

                new int[]{0, 0, 0},
                new int[]{-10, -5, -15},
                new int[]{0, 0, 0},
                new int[]{20, 40, 0},

                1,
                true

        ));

        eventos.add(new Evento(

                "INCENDIOS FORESTALES",

                "Grandes incendios están destruyendo bosques y afectando ciudades cercanas.",

                new String[]{
                        "Enviar ayuda inmediata",
                        "Priorizar otras áreas"
                },

                new int[]{10, -15},
                new int[]{5, -10},
                new int[]{0, 0},
                new int[]{-20, 10},

                1,
                true

        ));

        eventos.add(new Evento(

                "HACKER DEL HIMNO",

                "Un hacker cambió el himno nacional por reggaetón en televisión nacional.",

                new String[]{
                        "Investigar al hacker",
                        "Tomarlo con humor",
                        "Culpar a otro país"
                },

                new int[]{0, 0, 0},
                new int[]{5, 10, -10},
                new int[]{5, -5, 10},
                new int[]{-10, 0, -20},

                9,
                false

        ));

    }

    public Evento obtenerEvento() {

        ArrayList<Evento> disponibles = new ArrayList<>();

        for (Evento e : eventos) {

            if (mes >= e.mesMinimo) {

                disponibles.add(e);

            }

        }

        int indice = random.nextInt(disponibles.size());

        return disponibles.get(indice);

    }

    public void aplicarConsecuencias(Evento e, int opcion) {

        pais.bienestarAmbiental += e.ambiente[opcion];
        pais.bienestarPoblacion += e.poblacion[opcion];
        pais.poderMilitar += e.militar[opcion];
        pais.dinero += e.dinero[opcion];

        limitarEstadisticas();

    }

    public void limitarEstadisticas() {

        if (pais.bienestarAmbiental > 100)
            pais.bienestarAmbiental = 100;

        if (pais.bienestarAmbiental < 0)
            pais.bienestarAmbiental = 0;

        if (pais.bienestarPoblacion > 100)
            pais.bienestarPoblacion = 100;

        if (pais.bienestarPoblacion < 0)
            pais.bienestarPoblacion = 0;

        if (pais.poderMilitar > 100)
            pais.poderMilitar = 100;

        if (pais.poderMilitar < 0)
            pais.poderMilitar = 0;

    }

    public void verificarDerrota() {

        int estadisticasBajas = 0;

        if (pais.bienestarAmbiental <= 5)
            estadisticasBajas++;

        if (pais.bienestarPoblacion <= 5)
            estadisticasBajas++;

        if (pais.poderMilitar <= 5)
            estadisticasBajas++;

        if (pais.bienestarAmbiental == 0 ||
                pais.bienestarPoblacion == 0 ||
                pais.poderMilitar == 0 ||
                estadisticasBajas >= 3) {

            JOptionPane.showMessageDialog(

                    null,

                    "SU GOBIERNO HA COLAPSADO\n\n" +
                            "El país cayó en una crisis total y usted fue expulsado del poder.\n\n" +

                            "ESTADÍSTICAS FINALES\n\n" +

                            "Bienestar ambiental: " + pais.bienestarAmbiental +
                            "\nBienestar población: " + pais.bienestarPoblacion +
                            "\nPoder militar: " + pais.poderMilitar +
                            "\nDinero: " + pais.dinero

            );

            System.exit(0);

        }

    }

    public void mostrarFinal() {

        int puntaje =
                pais.bienestarAmbiental +
                        pais.bienestarPoblacion +
                        pais.poderMilitar;

        String resultado;

        if (puntaje >= 240) {

            resultado = "Excelente gobierno";

        } else if (puntaje >= 180) {

            resultado = "Gobierno regular";

        } else {

            resultado = "Mal gobierno";

        }

        JOptionPane.showMessageDialog(

                null,

                "FIN DEL MANDATO\n\n" +

                        "Presidente: " + pais.presidente +
                        "\nPaís: " + pais.nombrePais +

                        "\n\nRESULTADO: " + resultado +

                        "\n\nESTADÍSTICAS FINALES\n\n" +

                        "Bienestar ambiental: " + pais.bienestarAmbiental +
                        "\nBienestar población: " + pais.bienestarPoblacion +
                        "\nPoder militar: " + pais.poderMilitar +
                        "\nDinero: " + pais.dinero

        );

    }

}
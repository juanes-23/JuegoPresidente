import java.util.ArrayList;
import java.util.Random;

public class Juego {

    Pais pais = new Pais();

    ArrayList<Evento> eventos = new ArrayList<>();

    ArrayList<PaisBase> paisesDisponibles =
            new ArrayList<>();

    ArrayList<PresidenteBase> presidentesDisponibles =
            new ArrayList<>();

    Random random = new Random();

    VentanaJuego ventana;

    Evento eventoActual;

    int mes = 1;

    boolean terminado = false;

    // INICIAR JUEGO

    public void iniciar() {

        crearPaises();
        crearPresidentes();

        crearEventos();

        ventana = new VentanaJuego(this);

        System.out.println("Juego iniciado correctamente");

    }

    // INICIAR PARTIDA DESDE EL MENÚ

    public void iniciarPartida(
            String paisElegido,
            String presidenteElegido
    ) {

        System.out.println("Iniciando partida...");

        // APLICAR PAÍS

        for (PaisBase p : paisesDisponibles) {

            if (p.nombre.equals(paisElegido)) {

                pais.nombrePais = p.nombre;

                pais.bienestarAmbiental =
                        p.bienestarAmbiental;

                pais.bienestarPoblacion =
                        p.bienestarPoblacion;

                pais.poderMilitar =
                        p.poderMilitar;

                pais.dinero =
                        p.dinero;

                pais.popularidad =
                        p.popularidad;

                break;

            }

        }

        // APLICAR PRESIDENTE

        for (PresidenteBase p : presidentesDisponibles) {

            if (p.nombre.equals(presidenteElegido)) {

                pais.presidente = p.nombre;

                pais.bienestarAmbiental +=
                        p.bonoAmbiental;

                pais.bienestarPoblacion +=
                        p.bonoPoblacion;

                pais.poderMilitar +=
                        p.bonoMilitar;

                pais.dinero +=
                        p.bonoDinero;

                pais.popularidad +=
                        p.bonoPopularidad;

                break;

            }

        }

        limitarEstadisticas();

        siguienteMes();

    }

    // CREAR PAÍSES

    public void crearPaises() {

        paisesDisponibles.add(new PaisBase(
                "Colombia",
                60,
                65,
                50,
                60,
                70
        ));

        paisesDisponibles.add(new PaisBase(
                "Estados Unidos",
                45,
                60,
                90,
                95,
                55
        ));

        paisesDisponibles.add(new PaisBase(
                "Japón",
                85,
                80,
                40,
                75,
                70
        ));

        paisesDisponibles.add(new PaisBase(
                "Brasil",
                55,
                70,
                55,
                65,
                60
        ));

        paisesDisponibles.add(new PaisBase(
                "Alemania",
                75,
                75,
                65,
                85,
                65
        ));

    }

    // CREAR PRESIDENTES

    public void crearPresidentes() {

        presidentesDisponibles.add(new PresidenteBase(
                "Gustavo Petro",
                5,
                0,
                0,
                0,
                5
        ));

        presidentesDisponibles.add(new PresidenteBase(
                "Simon Bolivar",
                10,
                5,
                0,
                -5,
                10
        ));

        presidentesDisponibles.add(new PresidenteBase(
                "Donald Trump",
                0,
                0,
                15,
                -5,
                0
        ));

        presidentesDisponibles.add(new PresidenteBase(
                "Nicolas Maduro",
                0,
                10,
                0,
                5,
                10
        ));

    }

    // SIGUIENTE MES

public void siguienteMes() {

    System.out.println(
            "Entrando a siguienteMes"
    );

    if (terminado)
        return;

    if (mes > 48) {

        mostrarFinal();

        terminado = true;

        return;

    }

    verificarDerrota();

    if (terminado)
        return;

    ventana.actualizarDatos(
            pais,
            mes
    );

    eventoActual =
            obtenerEvento();

    if(eventoActual == null) {

        System.out.println(
                "eventoActual es NULL"
        );

        return;

    }

    ventana.mostrarEvento(
            eventoActual
    );

}

    // ELEGIR OPCIÓN

    public void elegirOpcion(int opcion) {

        if (terminado)
            return;

        if (opcion < 0 ||
                opcion >= eventoActual.opciones.length) {

            return;

        }

        aplicarConsecuencias(eventoActual, opcion);

        verificarDerrota();

        if (terminado)
            return;

        mes++;

        siguienteMes();

    }

    // CREAR EVENTOS

public void crearEventos() {

        // =================================================
// AÑO 1 (MESES 1-12)
// EVENTOS NORMALES
// =================================================

eventos.add(new Evento(

        "CRISIS ECONÓMICA",

        "La inflación comienza a subir y la población empieza a preocuparse.",

        new String[] {
                "Subir impuestos",
                "Pedir préstamos",
                "Ignorar problema"
        },

        new int[][] {
                {0,-10,0,15,-10},
                {0,-5,0,25,-5},
                {0,-15,0,-10,-20}
        },

        1,

        true,

        "imagenes/economia.png",

        "sonidos/crisis.wav"

));

eventos.add(new Evento(

        "PROTESTAS ESTUDIANTILES",

        "Miles de estudiantes protestan exigiendo mejores oportunidades.",

        new String[] {
                "Dialogar",
                "Enviar policía",
                "Ignorar"
        },

        new int[][] {
                {0,10,-5,-5,10},
                {0,-10,10,-5,-15},
                {0,-15,0,0,-20}
        },

        2,

        true,

        "imagenes/politica.png",

        "sonidos/protesta.wav"

));

eventos.add(new Evento(

        "SUBIDA DEL COMBUSTIBLE",

        "El combustible aumenta y los ciudadanos están molestos.",

        new String[] {
                "Subsidiar",
                "Dejar precios libres",
                "Subir más impuestos"
        },

        new int[][] {
                {0,10,0,-20,10},
                {0,-10,0,10,-10},
                {0,-15,0,20,-20}
        },

        3,

        true,

        "imagenes/economia.png",

        "sonidos/economia.wav"

));

eventos.add(new Evento(

        "AUMENTO DEL CRIMEN",

        "Las bandas criminales aumentan su presencia.",

        new String[] {
                "Más policía",
                "Programas sociales",
                "Militarizar ciudades"
        },

        new int[][] {
                {0,-5,10,-10,5},
                {0,10,-5,-15,10},
                {0,-15,15,-10,-10}
        },

        5,

        true,

        "imagenes/seguridad.png",

        "sonidos/seguridad.wav"

));

// =================================================
// AÑO 2 (MESES 13-24)
// EVENTOS MÁS DIFÍCILES
// =================================================

eventos.add(new Evento(

        "ESCÁNDALO DE CORRUPCIÓN",

        "Documentos secretos revelan corrupción dentro del gobierno.",

        new String[] {
                "Investigar",
                "Encubrir",
                "Culpar oposición"
        },

        new int[][] {
                {0,5,-5,-10,15},
                {0,-15,0,5,-25},
                {0,-10,5,0,-15}
        },

        13,

        true,

        "imagenes/politica.png",

        "sonidos/politica.wav"

));

eventos.add(new Evento(

        "INCENDIOS FORESTALES",

        "Grandes incendios destruyen reservas naturales.",

        new String[] {
                "Enviar ayuda",
                "No intervenir"
        },

        new int[][] {
                {15,5,0,-20,5},
                {-20,-10,0,10,-15}
        },

        15,

        true,

        "imagenes/ambiente.png",

        "sonidos/incendio.wav"

));

eventos.add(new Evento(

        "ATAQUE TERRORISTA",

        "Una explosión genera pánico nacional.",

        new String[] {
                "Reforzar seguridad",
                "Estado militar",
                "Mantener calma"
        },

        new int[][] {
                {0,-5,15,-15,5},
                {0,-15,20,-20,-10},
                {0,0,-5,0,5}
        },

        18,

        true,

        "imagenes/seguridad.png",

        "sonidos/explosion.wav"

));

eventos.add(new Evento(

        "PANDEMIA VIRAL",

        "Una enfermedad empieza a expandirse rápidamente.",

        new String[] {
                "Cerrar fronteras",
                "Mantener economía activa",
                "No hacer nada"
        },

        new int[][] {
                {0,15,-5,-25,5},
                {0,-10,0,10,-15},
                {0,-25,0,-10,-30}
        },

        20,

        true,

        "imagenes/misterio.png",

        "sonidos/misterio.wav"

));

// =================================================
// AÑO 3 (MESES 25-36)
// EVENTOS MUY DIFÍCILES
// =================================================

eventos.add(new Evento(

        "GUERRA INTERNACIONAL",

        "Otro país amenaza con iniciar una guerra.",

        new String[] {
                "Negociar",
                "Prepararse para guerra",
                "Ignorar amenazas"
        },

        new int[][] {
                {0,5,-10,-15,10},
                {0,-10,20,-25,5},
                {0,-20,-15,0,-25}
        },

        25,

        true,

        "imagenes/seguridad.png",

        "sonidos/explosion.wav"

));

eventos.add(new Evento(

        "COLAPSO ECONÓMICO",

        "La economía nacional entra en crisis extrema.",

        new String[] {
                "Recortar gastos",
                "Imprimir dinero",
                "Pedir rescate"
        },

        new int[][] {
                {0,-10,0,15,-10},
                {0,-20,0,30,-25},
                {0,-5,0,20,-15}
        },

        28,

        true,

        "imagenes/economia.png",

        "sonidos/crisis.wav"

));

eventos.add(new Evento(

        "REVUELTAS CIVILES",

        "La población sale violentamente a las calles.",

        new String[] {
                "Dialogar",
                "Represión militar",
                "Toque de queda"
        },

        new int[][] {
                {0,10,-5,-10,10},
                {0,-25,20,-15,-25},
                {0,-15,10,-5,-10}
        },

        30,

        true,

        "imagenes/politica.png",

        "sonidos/protesta.wav"

));

// =================================================
// AÑO 4 (MESES 37-48)
// LOCURA TOTAL
// =================================================

eventos.add(new Evento(

        "DRONES DESCONOCIDOS",

        "Objetos extraños sobrevuelan bases militares.",

        new String[] {
                "Investigar",
                "Ocultar información",
                "Ignorar"
        },

        new int[][] {
                {0,0,10,-10,5},
                {0,-10,0,0,-15},
                {0,-15,-10,0,-20}
        },

        37,

        true,

        "imagenes/misterio.png",

        "sonidos/misterio.wav"

));

eventos.add(new Evento(

        "MENSAJE EXTRATERRESTRE",

        "Una señal desconocida llega desde el espacio.",

        new String[] {
                "Responder",
                "Ocultar al mundo",
                "Destruir señal"
        },

        new int[][] {
                {5,10,-5,-15,10},
                {0,-15,0,0,-20},
                {-5,-10,10,-5,-10}
        },

        40,

        true,

        "imagenes/misterio.png",

        "sonidos/misterio.wav"

));

eventos.add(new Evento(

        "SOCIEDAD ILUMINATI",

        "Una organización secreta intenta manipular el gobierno.",

        new String[] {
                "Unirse",
                "Exponerlos",
                "Combatirlos"
        },

        new int[][] {
                {0,-10,10,25,-15},
                {0,10,-5,-15,15},
                {0,-15,20,-20,-10}
        },

        43,

        true,

        "imagenes/misterio.png",

        "sonidos/misterio.wav"

));

eventos.add(new Evento(

        "INVASIÓN ALIENÍGENA",

        "Naves extraterrestres aparecen sobre las principales ciudades.",

        new String[] {
                "Atacar",
                "Negociar",
                "Evacuar ciudades"
        },

        new int[][] {
                {-10,-20,25,-25,5},
                {5,10,-10,-10,15},
                {-5,-5,-5,-30,-10}
        },

        46,

        true,

        "imagenes/misterio.png",

        "sonidos/explosion.wav"

));

}

    // OBTENER EVENTO

    public Evento obtenerEvento() {

    System.out.println(
            "Buscando evento..."
    );

    ArrayList<Evento> disponibles =
            new ArrayList<>();

    for (Evento e : eventos) {

        // AÑO 1
        if(
                mes >= 1 &&
                mes <= 12 &&
                e.mesMinimo >= 1 &&
                e.mesMinimo <= 12
        ) {

            disponibles.add(e);

        }

        // AÑO 2
        if(
                mes >= 13 &&
                mes <= 24 &&
                e.mesMinimo >= 13 &&
                e.mesMinimo <= 24
        ) {

            disponibles.add(e);

        }

        // AÑO 3
        if(
                mes >= 25 &&
                mes <= 36 &&
                e.mesMinimo >= 25 &&
                e.mesMinimo <= 36
        ) {

            disponibles.add(e);

        }

        // AÑO 4
        if(
                mes >= 37 &&
                mes <= 48 &&
                e.mesMinimo >= 37 &&
                e.mesMinimo <= 48
        ) {

            disponibles.add(e);

        }

    }

    System.out.println(
            "Eventos disponibles: "
            + disponibles.size()
    );

    if (disponibles.isEmpty()) {

        System.out.println(
                "NO HAY EVENTOS"
        );

        return null;

    }

    int indice =
            random.nextInt(
                    disponibles.size()
            );

    Evento seleccionado =
            disponibles.get(indice);

    System.out.println(
            "Evento elegido: "
            + seleccionado.titulo
    );

    return seleccionado;

}

    // APLICAR CONSECUENCIAS

    public void aplicarConsecuencias(
            Evento e,
            int opcion
    ) {

        pais.bienestarAmbiental +=
                e.efectos[opcion][0];

        pais.bienestarPoblacion +=
                e.efectos[opcion][1];

        pais.poderMilitar +=
                e.efectos[opcion][2];

        pais.dinero +=
                e.efectos[opcion][3];

        pais.popularidad +=
                e.efectos[opcion][4];

        limitarEstadisticas();

    }

    // LIMITAR ESTADÍSTICAS

    public void limitarEstadisticas() {

        pais.bienestarAmbiental =
                limitar(pais.bienestarAmbiental);

        pais.bienestarPoblacion =
                limitar(pais.bienestarPoblacion);

        pais.poderMilitar =
                limitar(pais.poderMilitar);

        pais.dinero =
                limitar(pais.dinero);

        pais.popularidad =
                limitar(pais.popularidad);

    }

    public int limitar(int valor) {

        if (valor > 100)
            return 100;

        if (valor < 0)
            return 0;

        return valor;

    }

    // VERIFICAR DERROTA

    public void verificarDerrota() {

        if (
                pais.bienestarAmbiental <= 0 ||
                pais.bienestarPoblacion <= 0 ||
                pais.poderMilitar <= 0 ||
                pais.popularidad <= 0
        ) {

            ventana.mostrarMensaje(
                    "EL GOBIERNO COLAPSÓ"
            );

            terminado = true;

        }

    }

    // FINAL

    public void mostrarFinal() {

        ventana.mostrarMensaje(
                "FIN DEL MANDATO"
        );

    }

}
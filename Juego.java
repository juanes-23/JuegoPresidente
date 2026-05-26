import java.util.ArrayList;
import java.util.Random;

public class Juego {

    Pais pais = new Pais();

    ArrayList<Evento> eventos = new ArrayList<>();

    Random random = new Random();

    VentanaJuego ventana;

    Evento eventoActual;

    int mes = 1;

    boolean terminado = false;

    // INICIAR JUEGO

    public void iniciar() {

        crearEventos();

        ventana = new VentanaJuego(this);

        System.out.println("Juego iniciado correctamente");

    }

    // INICIAR PARTIDA DESDE EL MENÚ

    public void iniciarPartida(
        String nombrePais,
        String nombrePresidente
) {

    System.out.println("Iniciando partida...");

    pais.nombrePais = nombrePais;

    pais.presidente = nombrePresidente;

    // ESTADÍSTICAS INICIALES

    pais.bienestarAmbiental = 70;
    pais.bienestarPoblacion = 70;
    pais.poderMilitar = 70;
    pais.dinero = 70;
    pais.popularidad = 70;

    siguienteMes();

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

eventos.add(new Evento(

        "HUELGA DE TRANSPORTE",

        "Conductores bloquean las principales carreteras del país.",

        new String[] {
                "Negociar",
                "Usar fuerza",
                "Ignorar"
        },

        new int[][] {
                {0,10,-5,-10,10},
                {0,-15,10,-5,-20},
                {0,-10,0,-15,-15}
        },

        1,

        true,

        "imagenes/politica.png",

        "sonidos/protesta.wav"

));

eventos.add(new Evento(

        "ESCASEZ DE ALIMENTOS",

        "Supermercados comienzan a quedarse sin productos básicos.",

        new String[] {
                "Importar comida",
                "Racionar",
                "No intervenir"
        },

        new int[][] {
                {0,10,0,-20,10},
                {0,-5,0,-5,-5},
                {0,-20,0,0,-25}
        },

        2,

        true,

        "imagenes/economia.png",

        "sonidos/crisis.wav"

));

eventos.add(new Evento(

        "FUGA DE EMPRESAS",

        "Varias empresas amenazan con abandonar el país.",

        new String[] {
                "Bajar impuestos",
                "Presionarlas",
                "Ignorarlas"
        },

        new int[][] {
                {0,5,0,-15,10},
                {0,-10,5,5,-15},
                {0,-15,0,-20,-20}
        },

        4,

        true,

        "imagenes/economia.png",

        "sonidos/economia.wav"

));

eventos.add(new Evento(

        "CRISIS EN HOSPITALES",

        "Los hospitales están colapsando por falta de recursos.",

        new String[] {
                "Invertir dinero",
                "Privatizar",
                "Ignorar"
        },

        new int[][] {
                {0,15,0,-20,10},
                {0,-5,0,10,-10},
                {0,-25,0,0,-25}
        },

        6,

        true,

        "imagenes/politica.png",

        "sonidos/crisis.wav"

));

eventos.add(new Evento(

        "CONTAMINACIÓN INDUSTRIAL",

        "Grandes fábricas contaminan ríos y ciudades.",

        new String[] {
                "Multar empresas",
                "Permitir producción",
                "Cerrar fábricas"
        },

        new int[][] {
                {15,5,0,-10,5},
                {-20,-5,0,15,-10},
                {20,-10,0,-25,-5}
        },

        8,

        true,

        "imagenes/ambiente.png",

        "sonidos/incendio.wav"

));

eventos.add(new Evento(

        "ESCÁNDALO POLICIAL",

        "Videos de abuso policial se vuelven virales.",

        new String[] {
                "Investigar",
                "Defender policía",
                "Censurar medios"
        },

        new int[][] {
                {0,10,-5,-5,10},
                {0,-15,10,0,-20},
                {0,-10,0,-5,-15}
        },

        10,

        true,

        "imagenes/politica.png",

        "sonidos/protesta.wav"

));

eventos.add(new Evento(

        "SEQUÍA NACIONAL",

        "La falta de lluvia afecta el suministro de agua.",

        new String[] {
                "Ahorrar agua",
                "Construir reservas",
                "Ignorar"
        },

        new int[][] {
                {10,5,0,-10,5},
                {15,10,0,-20,10},
                {-25,-15,0,0,-20}
        },

        12,

        true,

        "imagenes/ambiente.png",

        "sonidos/misterio.wav"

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

eventos.add(new Evento(

        "ATAQUE HACKER",

        "Hackers atacan sistemas del gobierno.",

        new String[] {
                "Reforzar seguridad",
                "Apagar internet",
                "Pagar rescate"
        },

        new int[][] {
                {0,5,5,-15,5},
                {0,-15,0,-5,-20},
                {0,-5,0,-25,-10}
        },

        13,

        true,

        "imagenes/misterio.png",

        "sonidos/misterio.wav"

));

eventos.add(new Evento(

        "CRISIS ENERGÉTICA",

        "El país sufre apagones constantes.",

        new String[] {
                "Invertir energía",
                "Racionar electricidad",
                "Ignorar"
        },

        new int[][] {
                {5,10,0,-20,10},
                {0,-5,0,-5,-10},
                {-10,-20,0,0,-25}
        },

        15,

        true,

        "imagenes/economia.png",

        "sonidos/crisis.wav"

));

eventos.add(new Evento(

        "CARTEL CRIMINAL",

        "Un cartel gana control en varias ciudades.",

        new String[] {
                "Operativo militar",
                "Negociar",
                "Ignorar"
        },

        new int[][] {
                {0,-10,20,-20,5},
                {0,-15,-5,5,-20},
                {0,-25,-15,0,-30}
        },

        17,

        true,

        "imagenes/seguridad.png",

        "sonidos/explosion.wav"

));

eventos.add(new Evento(

        "ESPÍAS EXTRANJEROS",

        "Agentes infiltrados roban información militar.",

        new String[] {
                "Capturarlos",
                "Ocultar información",
                "Ignorar"
        },

        new int[][] {
                {0,5,10,-10,10},
                {0,-10,0,0,-15},
                {0,-15,-10,0,-20}
        },

        19,

        true,

        "imagenes/seguridad.png",

        "sonidos/misterio.wav"

));

eventos.add(new Evento(

        "REBELIÓN MILITAR",

        "Algunos militares cuestionan tu liderazgo.",

        new String[] {
                "Negociar",
                "Purgar ejército",
                "Dar más poder"
        },

        new int[][] {
                {0,5,-10,-5,10},
                {0,-10,15,-10,-15},
                {0,-15,20,-20,-10}
        },

        22,

        true,

        "imagenes/seguridad.png",

        "sonidos/explosion.wav"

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

eventos.add(new Evento(

        "CRISIS MIGRATORIA",

        "Miles de personas cruzan la frontera.",

        new String[] {
                "Aceptar migrantes",
                "Cerrar frontera",
                "Deportarlos"
        },

        new int[][] {
                {0,10,-5,-20,10},
                {0,-10,5,-5,-15},
                {0,-20,10,-10,-25}
        },

        25,

        true,

        "imagenes/politica.png",

        "sonidos/protesta.wav"

));

eventos.add(new Evento(

        "SATÉLITE DESTRUIDO",

        "Un satélite militar explota misteriosamente.",

        new String[] {
                "Investigar",
                "Acusar enemigo",
                "Ocultarlo"
        },

        new int[][] {
                {0,0,10,-15,5},
                {0,-10,20,-20,-10},
                {0,-5,-5,0,-15}
        },

        28,

        true,

        "imagenes/misterio.png",

        "sonidos/explosion.wav"

));

eventos.add(new Evento(

        "REVOLUCIÓN DIGITAL",

        "La IA comienza a reemplazar millones de empleos.",

        new String[] {
                "Regular IA",
                "Impulsar tecnología",
                "Ignorar"
        },

        new int[][] {
                {0,10,-5,-10,10},
                {0,-10,0,20,-10},
                {0,-20,0,0,-20}
        },

        31,

        true,

        "imagenes/economia.png",

        "sonidos/misterio.wav"

));

eventos.add(new Evento(

        "FALLA NUCLEAR",

        "Una planta nuclear presenta fallas graves.",

        new String[] {
                "Evacuar zona",
                "Ocultarlo",
                "Cerrar planta"
        },

        new int[][] {
                {-10,10,0,-20,10},
                {-25,-15,0,5,-25},
                {10,-5,0,-15,-5}
        },

        34,

        true,

        "imagenes/ambiente.png",

        "sonidos/explosion.wav"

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

eventos.add(new Evento(

        "APAGÓN MUNDIAL",

        "El planeta pierde electricidad durante horas.",

        new String[] {
                "Declarar emergencia",
                "Militarizar ciudades",
                "Esperar"
        },

        new int[][] {
                {0,10,10,-20,10},
                {0,-20,20,-10,-20},
                {0,-25,-10,0,-30}
        },

        37,

        true,

        "imagenes/misterio.png",

        "sonidos/misterio.wav"

));

eventos.add(new Evento(

        "CIENTÍFICO DESAPARECIDO",

        "Un científico importante desaparece misteriosamente.",

        new String[] {
                "Buscarlo",
                "Ocultar caso",
                "Ignorar"
        },

        new int[][] {
                {0,5,0,-10,10},
                {0,-10,0,0,-15},
                {0,-15,0,0,-20}
        },

        39,

        true,

        "imagenes/misterio.png",

        "sonidos/misterio.wav"

));

eventos.add(new Evento(

        "BASE SECRETA EN LA LUNA",

        "Se filtran imágenes de estructuras extrañas en la Luna.",

        new String[] {
                "Investigar",
                "Negarlo",
                "Aliarse"
        },

        new int[][] {
                {0,10,-5,-15,15},
                {0,-15,0,0,-20},
                {5,-5,15,-20,5}
        },

        42,

        true,

        "imagenes/misterio.png",

        "sonidos/misterio.wav"

));

eventos.add(new Evento(

        "PORTAL DIMENSIONAL",

        "Un extraño portal aparece en una ciudad.",

        new String[] {
                "Entrar",
                "Destruirlo",
                "Aislar zona"
        },

        new int[][] {
                {0,-10,10,-15,5},
                {-10,5,15,-20,10},
                {0,-5,5,-10,-5}
        },

        45,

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
                e.mesMinimo <= 12 &&
                (!e.yaOcurrio || e.repetible)
        ) {

        disponibles.add(e);

        }

        // AÑO 2
        if(
                mes >= 13 &&
                mes <= 24 &&
                e.mesMinimo >= 13 &&
                e.mesMinimo <= 24
                && (!e.yaOcurrio || e.repetible)
        ) {

            disponibles.add(e);

        }

        // AÑO 3
        if(
                mes >= 25 &&
                mes <= 36 &&
                e.mesMinimo >= 25 &&
                e.mesMinimo <= 36
                && (!e.yaOcurrio || e.repetible)
        ) {

            disponibles.add(e);

        }

        // AÑO 4
        if(
                mes >= 37 &&
                mes <= 48 &&
                e.mesMinimo >= 37 &&
                e.mesMinimo <= 48
                && (!e.yaOcurrio || e.repetible)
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

            seleccionado.yaOcurrio = true;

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

    // AMBIENTE
    if(pais.bienestarAmbiental > 100)
        pais.bienestarAmbiental = 100;

    if(pais.bienestarAmbiental < 0)
        pais.bienestarAmbiental = 0;

    // POBLACIÓN
    if(pais.bienestarPoblacion > 100)
        pais.bienestarPoblacion = 100;

    if(pais.bienestarPoblacion < 0)
        pais.bienestarPoblacion = 0;

    // MILITAR
    if(pais.poderMilitar > 100)
        pais.poderMilitar = 100;

    if(pais.poderMilitar < 0)
        pais.poderMilitar = 0;

    // DINERO
    if(pais.dinero < -200)
    pais.dinero = -200;

    // POPULARIDAD
    if(pais.popularidad > 100)
        pais.popularidad = 100;

    if(pais.popularidad < 0)
        pais.popularidad = 0;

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
            pais.popularidad <= 0 ||
            pais.dinero <= -200

    ) {

        if(pais.dinero <= -200) {

            ventana.mostrarMensaje(
                    "EL PAÍS QUEBRÓ\n" +
                    "La deuda nacional llegó a niveles extremos."
            );

        }

        else {

            ventana.mostrarMensaje(
                    "EL GOBIERNO COLAPSÓ"
            );

        }

        terminado = true;

    }

}

    // FINAL

    public void mostrarFinal() {

    int promedio = (

            pais.bienestarAmbiental +
            pais.bienestarPoblacion +
            pais.poderMilitar +
            pais.dinero +
            pais.popularidad

    ) / 5;

    String resultado = "";

    if(promedio >= 80) {

        resultado =
                "MANDATO HISTÓRICO\n" +
                "Tu gobierno será recordado como uno de los mejores.";

    }

    else if(promedio >= 60) {

        resultado =
                "BUEN MANDATO\n" +
                "El país terminó estable y fuerte.";

    }

    else if(promedio >= 40) {

        resultado =
                "MANDATO REGULAR\n" +
                "Sobreviviste, pero el país quedó dividido.";

    }

    else if(promedio >= 20) {

        resultado =
                "MAL MANDATO\n" +
                "La población perdió la confianza en ti.";

    }

    else {

        resultado =
                "DESASTRE NACIONAL\n" +
                "Tu gobierno dejó al país al borde del colapso.";

    }

    ventana.mostrarMensaje(
            "FIN DEL MANDATO\n\n" +
            resultado
    );

}

}
public class Evento {

    String titulo;
    String descripcion;
    String[] opciones;

    // efectos[opcion][estadistica]
    // estadistica: 0 ambiente, 1 poblacion, 2 militar, 3 dinero, 4 popularidad
    int[][] efectos;

    int mesMinimo;
    boolean repetible;
    
    boolean yaOcurrio = false;

    String imagen;
    String sonido;

    public Evento(
            String titulo,
            String descripcion,
            String[] opciones,
            int[][] efectos,
            int mesMinimo,
            boolean repetible,
            String imagen,
            String sonido) {

        this.titulo = titulo;
        this.descripcion = descripcion;
        this.opciones = opciones;
        this.efectos = efectos;
        this.mesMinimo = mesMinimo;
        this.repetible = repetible;
        this.imagen = imagen;
        this.sonido = sonido;
    }
}
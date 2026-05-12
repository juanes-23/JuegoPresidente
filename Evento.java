public class Evento {

    String titulo;
    String descripcion;

    String[] opciones;

    int[] ambiente;
    int[] poblacion;
    int[] militar;
    int[] dinero;

    int mesMinimo;

    boolean repetible;

    public Evento(
            String titulo,
            String descripcion,
            String[] opciones,
            int[] ambiente,
            int[] poblacion,
            int[] militar,
            int[] dinero,
            int mesMinimo,
            boolean repetible
    ) {

        this.titulo = titulo;
        this.descripcion = descripcion;

        this.opciones = opciones;

        this.ambiente = ambiente;
        this.poblacion = poblacion;
        this.militar = militar;
        this.dinero = dinero;

        this.mesMinimo = mesMinimo;

        this.repetible = repetible;

    }

}
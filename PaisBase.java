public class PaisBase {

    String nombre;

    int bienestarAmbiental;
    int bienestarPoblacion;
    int poderMilitar;
    int dinero;
    int popularidad;

    public PaisBase(String nombre,
                    int bienestarAmbiental,
                    int bienestarPoblacion,
                    int poderMilitar,
                    int dinero,
                    int popularidad) {

        this.nombre = nombre;
        this.bienestarAmbiental = bienestarAmbiental;
        this.bienestarPoblacion = bienestarPoblacion;
        this.poderMilitar = poderMilitar;
        this.dinero = dinero;
        this.popularidad = popularidad;
    }
}
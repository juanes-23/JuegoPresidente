public class PresidenteBase {

    String nombre;
    int bonoAmbiental;
    int bonoPoblacion;
    int bonoMilitar;
    int bonoDinero;
    int bonoPopularidad;

    public PresidenteBase(String nombre,
                          int bonoAmbiental,
                          int bonoPoblacion,
                          int bonoMilitar,
                          int bonoDinero,
                          int bonoPopularidad) {

        this.nombre = nombre;
        this.bonoAmbiental = bonoAmbiental;
        this.bonoPoblacion = bonoPoblacion;
        this.bonoMilitar = bonoMilitar;
        this.bonoDinero = bonoDinero;
        this.bonoPopularidad = bonoPopularidad;
    }
}
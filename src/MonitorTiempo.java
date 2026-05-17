import java.util.ArrayList;
import java.util.List;

public class MonitorTiempo {

    private float temperatura;
    private List<Pantalla> pantallas;

    public MonitorTiempo() {
        pantallas = new ArrayList<>();
    }

    public void registerPantalla(Pantalla pantalla) {
        pantallas.add(pantalla);
    }

    public void removePantalla(Pantalla pantalla) {
        pantallas.remove(pantalla);
    }

    public float getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(float temperatura) {
        this.temperatura = temperatura;
        mostrar();
    }
    //Mostrar() es igual a notify()
    private void mostrar() {
        for (Pantalla pantalla : pantallas) {
            pantalla.mostrarEnPantalla(temperatura);
        }
    }
}

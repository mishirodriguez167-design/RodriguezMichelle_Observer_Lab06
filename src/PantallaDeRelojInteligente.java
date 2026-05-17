public class PantallaDeRelojInteligente implements Pantalla {

    @Override
    public void mostrarEnPantalla(float numero) {
        System.out.println("La temperatura en Pantalla de Reloj Inteligente es: " + numero + " °C");
    }
}
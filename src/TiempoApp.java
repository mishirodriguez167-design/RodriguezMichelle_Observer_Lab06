public class TiempoApp {

    public static void main(String[] args) {
        MonitorTiempo monitor = new MonitorTiempo();

        Pantalla lcd = new PantallaLCD();
        Pantalla pc = new VentanaDeComputador();
        Pantalla reloj = new PantallaDeRelojInteligente();

        monitor.registerPantalla(lcd);
        monitor.registerPantalla(pc);
        monitor.registerPantalla(reloj);

        monitor.setTemperatura(25.5f);
        System.out.println();

        monitor.setTemperatura(30.2f);
        System.out.println();

        monitor.removePantalla(pc);

        monitor.setTemperatura(18.7f);
    }
}

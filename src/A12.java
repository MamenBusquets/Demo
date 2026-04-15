
public class A12 {

	public static void main(String[] args) {
        Videojuego videojuego1 = new Videojuego("Minecraft", 2011, 26.95);
        VideojuegoAccion videojuego2 = new VideojuegoAccion("Hades", 2020, 24.99, "Alto");
        VideojuegoEstrategia videojuego3 = new VideojuegoEstrategia("Banished", 2014, 18.50, true);
        Shooter videojuego4 = new Shooter("Doom", 1993, 19.99, "Alto", "Escopeta");
        Plataformas videojuego5 = new Plataformas("Super Mario Bros", 1985, 14.99, "Medio", 100);
        RTS videojuego6 = new RTS("StarCraft", 1998, 24.99, true, 3);
        Turnos videojuego7 = new Turnos("Civilization VI", 2016, 39.99, true, 90);

        System.out.println(videojuego1);
        System.out.println("Duración estimada: " + videojuego1.calcularDuracionPartida() + " minutos");
        System.out.println();

        System.out.println(videojuego2);
        System.out.println("Duración estimada: " + videojuego2.calcularDuracionPartida() + " minutos");
        System.out.println();

        System.out.println(videojuego3);
        System.out.println("Duración estimada: " + videojuego3.calcularDuracionPartida() + " minutos");
        System.out.println();

        System.out.println(videojuego4);
        System.out.println("Duración estimada: " + videojuego4.calcularDuracionPartida() + " minutos");
        System.out.println();

        System.out.println(videojuego5);
        System.out.println("Duración estimada: " + videojuego5.calcularDuracionPartida() + " minutos");
        System.out.println();

        System.out.println(videojuego6);
        System.out.println("Duración estimada: " + videojuego6.calcularDuracionPartida() + " minutos");
        System.out.println();

        System.out.println(videojuego7);
        System.out.println("Duración estimada: " + videojuego7.calcularDuracionPartida() + " minutos");
    }
}

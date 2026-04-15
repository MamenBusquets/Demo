public class VideojuegoAccion extends Videojuego {

	// Propiedades
	private String ritmo;

	// Constructores
	public VideojuegoAccion(String titulo, int anyoSalida, double precio, String ritmo) {
		super(titulo, anyoSalida, precio);
		this.ritmo = ritmo;
	}

	// Métodos
	@Override
	public int calcularDuracionPartida() {
		
		if (ritmo.equalsIgnoreCase("Alto")) {
			return 30;
			
		} else if (ritmo.equalsIgnoreCase("Medio")) {
			return 45;
			
		} else {
			return 60;
		}
	}

	@Override
	public String toString() {
		return super.toString() + ", ritmo: " + ritmo;
	}
}
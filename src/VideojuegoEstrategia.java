public class VideojuegoEstrategia extends Videojuego {

	// Propiedades
	private boolean tieneGestionRecursos;

	// Constructores
	public VideojuegoEstrategia(String titulo, int anyoSalida, double precio, boolean tieneGestionRecursos) {
		super(titulo, anyoSalida, precio);
		this.tieneGestionRecursos = tieneGestionRecursos;
	}

	// Métodos
	@Override
	public int calcularDuracionPartida() {
		if (tieneGestionRecursos) {
			return 120;
		} else {
			return 90;
		}
	}

	@Override
	public String toString() {
		return super.toString() + ", gestión de recursos: " + tieneGestionRecursos;
	}
}
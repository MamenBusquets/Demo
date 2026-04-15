public class Turnos extends VideojuegoEstrategia {

	// Propiedades
	private int duracionMediaPartida;

	// Constructores
	public Turnos(String titulo, int anyoSalida, double precio, boolean tieneGestionRecursos, int duracionMediaPartida) {
		super(titulo, anyoSalida, precio, tieneGestionRecursos);
		this.duracionMediaPartida = duracionMediaPartida;
	}

	// Métodos
	@Override
	public int calcularDuracionPartida() {
		return duracionMediaPartida;
	}

	@Override
	public String toString() {
		return super.toString() + ", duración media: " + duracionMediaPartida;
	}
}

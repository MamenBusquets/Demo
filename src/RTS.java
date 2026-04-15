public class RTS extends VideojuegoEstrategia {

	// Propiedades
	private int numFacciones;

	// Constructores
	public RTS(String titulo, int anyoSalida, double precio, boolean tieneGestionRecursos, int numFacciones) {
		super(titulo, anyoSalida, precio, tieneGestionRecursos);
		this.numFacciones = numFacciones;
	}

	// Métodos
	@Override
	public int calcularDuracionPartida() {
		if (numFacciones == 2) {
			return 90;
		} else if (numFacciones == 3) {
			return 120;
		} else if (numFacciones > 3) {
			return 150;
		} else {
			return super.calcularDuracionPartida();
		}
	}

	@Override
	public String toString() {
		return super.toString() + ", facciones: " + numFacciones;
	}
}
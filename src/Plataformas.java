public class Plataformas extends VideojuegoAccion {

	// Propiedades
	private int numMonedas;

	// Constructores
	public Plataformas(String titulo, int anyoSalida, double precio, String ritmo, int numMonedas) {
		super(titulo, anyoSalida, precio, ritmo);
		this.numMonedas = numMonedas;
	}

	// Métodos
	@Override
	public int calcularDuracionPartida() {
		if (numMonedas > 100) {
			return 80;
		} else if (numMonedas >= 51) {
			return 60;
		} else {
			return 45;
		}
	}

	@Override
	public String toString() {
		return super.toString() + ", monedas: " + numMonedas;
	}
}
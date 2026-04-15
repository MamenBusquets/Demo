public class Shooter extends VideojuegoAccion {

	// Propiedades
	private String tipoArmaPrincipal;

	// Constructores
	public Shooter(String titulo, int anyoSalida, double precio, String ritmo, String tipoArmaPrincipal) {
		super(titulo, anyoSalida, precio, ritmo);
		this.tipoArmaPrincipal = tipoArmaPrincipal;
	}


	@Override
	public int calcularDuracionPartida() {
		if (tipoArmaPrincipal.equalsIgnoreCase("Francotirador")) {
			return 50;
		} else if (tipoArmaPrincipal.equalsIgnoreCase("Escopeta")) {
			return 35;
		} else {
			return 40;
		}
	}

	@Override
	public String toString() {
		return super.toString() + ", arma principal: " + tipoArmaPrincipal;
	}
}
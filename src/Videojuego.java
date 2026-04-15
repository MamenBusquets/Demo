public class Videojuego {

	// Propiedades
	private String titulo;
	private int anyoSalida;
	private double precio;

	// Constructores
	public Videojuego(String titulo, int anyoSalida, double precio) {
		this.titulo = titulo;
		this.anyoSalida = anyoSalida;
		this.precio = precio;
	}

	// Métodos
	public int calcularDuracionPartida() {
		return 60;
	}

	@Override
	public String toString() {
		return "Título: " + titulo + ", año: " + anyoSalida + ", precio: " + precio;
	}
}
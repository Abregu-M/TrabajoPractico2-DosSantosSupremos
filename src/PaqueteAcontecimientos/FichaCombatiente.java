package PaqueteAcontecimientos;

import java.util.ArrayList;
import java.util.List;

public class FichaCombatiente {
	private final int id;
    private final String nombre;
    private final int vidaActual;
    private final int vidaMaxima;
    private final int energiaActual;
    private final int energiaMaxima;
    private final List<FichaTecnica> tecnicas;
	
    public FichaCombatiente(int id, String nombre, int vidaActual, int vidaMaxima, int energiaActual, int energiaMaxima,
			List<FichaTecnica> tecnicas) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.vidaActual = vidaActual;
		this.vidaMaxima = vidaMaxima;
		this.energiaActual = energiaActual;
		this.energiaMaxima = energiaMaxima;
		this.tecnicas = new ArrayList<>(tecnicas);
	}

	public int getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}

	public int getVidaActual() {
		return vidaActual;
	}

	public int getVidaMaxima() {
		return vidaMaxima;
	}

	public int getEnergiaActual() {
		return energiaActual;
	}

	public int getEnergiaMaxima() {
		return energiaMaxima;
	}

	public List<FichaTecnica> getTecnicas() {
		return tecnicas;
	}
}
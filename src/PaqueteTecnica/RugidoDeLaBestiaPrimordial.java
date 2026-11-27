package PaqueteTecnica;

import PaqueteCombatiente.Combatiente;

public class RugidoDeLaBestiaPrimordial extends Tecnica {
	private final static int COSTO_ENERGIA = 15;
	private final static int DANIO = 30;	
	
	public RugidoDeLaBestiaPrimordial() {
		super("Rugido de la Bestia Primordial", COSTO_ENERGIA);
	}

	@Override
	public void ejecutar(Combatiente ejecutor, Combatiente objetivo) {
		validarObjetivo(ejecutor, objetivo, false);
		objetivo.recibirDanio(ejecutor.modificarDanioProvocado(DANIO));
	}
	
	@Override
	public String getDescripcion() {
	    return "Costo: " + COSTO_ENERGIA + " energía. "
	            + "Inflige " + DANIO + " de daño.";
	}
}

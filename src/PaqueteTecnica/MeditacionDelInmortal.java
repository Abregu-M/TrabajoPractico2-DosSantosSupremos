package PaqueteTecnica;

import PaqueteCombatiente.Combatiente;

public class MeditacionDelInmortal extends Tecnica {
	private final static int COSTO_ENERGIA = 35;
	private final static int CURACION = 15;
	
	@Override
	public boolean esRecuperacion() {
		return true;
	}

	public MeditacionDelInmortal() {
		super("Meditacion del Inmortal", COSTO_ENERGIA);
	}

	@Override
	public void ejecutar(Combatiente ejecutor, Combatiente objetivo) {
		validarObjetivo(ejecutor, objetivo, true);
		ejecutor.recuperarVida(CURACION);
	}
	
	@Override
	public String getDescripcion() {
	    return "Costo: " + COSTO_ENERGIA + " energía. "
	            + "El usuario recupera " + CURACION + " puntos de vida.";
	}
}

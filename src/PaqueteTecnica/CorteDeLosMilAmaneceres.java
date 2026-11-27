package PaqueteTecnica;

import PaqueteCombatiente.Combatiente;

public class CorteDeLosMilAmaneceres extends Tecnica {
	private final static int COSTO_ENERGIA = 8;
	private final static int DANIO = 20;
	
	public CorteDeLosMilAmaneceres() {
		super("Corte de los Mil Amaneceres", COSTO_ENERGIA);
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

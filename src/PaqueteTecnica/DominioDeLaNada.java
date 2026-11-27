package PaqueteTecnica;

import PaqueteCombatiente.Combatiente;

public class DominioDeLaNada extends Tecnica {
	private final static int COSTO_ENERGIA = 7;
	private final static int DANIO = 15;	
	
	public DominioDeLaNada() {
		super("Dominio de la Nada", COSTO_ENERGIA);
	}

	@Override
	public void ejecutar(Combatiente ejecutor, Combatiente objetivo) {
		validarObjetivo(ejecutor, objetivo, false);
		objetivo.recibirDanio(ejecutor.modificarDanioProvocado(DANIO));
		objetivo.perderEnergia(COSTO_ENERGIA);
	}
	
	@Override
	public String getDescripcion() {
	    return "Costo: " + COSTO_ENERGIA + " energía. "
	            + "Inflige " + DANIO + " de daño.";
	}
}

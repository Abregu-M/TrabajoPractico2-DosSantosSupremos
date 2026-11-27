package PaqueteTecnica;

import PaqueteCombatiente.Combatiente;

public class MuroDelCuerpoDorado extends Tecnica {
	private final static int COSTO_ENERGIA = 20;
	private final static int DEFENSA = 5;	
	
	@Override
	public boolean esDefensiva() {
		return true;
	}

	public MuroDelCuerpoDorado() {
		super("Muro del Cuerpo Dorado", COSTO_ENERGIA);
	}

	@Override
	public void ejecutar(Combatiente ejecutor, Combatiente objetivo) {
		validarObjetivo(ejecutor, objetivo, true);
		ejecutor.activarDefensa(DEFENSA);
	}
	
	@Override
	public String getDescripcion() {
	    return "Costo: " + COSTO_ENERGIA + " energía. "
	            + "Todo el daño recibido se reduce " + DEFENSA + " puntos hasta finalizar el asalto.";
	}
}

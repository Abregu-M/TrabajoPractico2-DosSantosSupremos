package PaqueteTecnica;

import PaqueteCombatiente.Combatiente;
import PaqueteEfectos.Veneno;

public class AguijonDeLaSerpienteInmortal extends Tecnica{
	private final static int COSTO_ENERGIA = 20;
	private final static int DANIO = 15;
	private final static int DURACION = 2;
	
	public AguijonDeLaSerpienteInmortal() {
		super("Aguijon de la Serpiente", COSTO_ENERGIA);
	}

	@Override
	public void ejecutar(Combatiente ejecutor, Combatiente objetivo) {
	    validarObjetivo(ejecutor, objetivo, false);

	    objetivo.recibirDanio(ejecutor.modificarDanioProvocado(DANIO));
	    objetivo.agregarEfecto(new Veneno(DANIO, DURACION));
	}
	
	@Override
	public String getDescripcion() {
	    return "Costo: " + COSTO_ENERGIA + " energía. "
	            + "Inflige " + DANIO + " de daño por 3 turnos.";
	}
}
package PaqueteTecnica;

import PaqueteCombatiente.Combatiente;
import PaqueteEfectos.Veneno;

public class AguijonDeLaSerpienteInmortal extends Tecnica{
	
	private final static int DANIO_VENENO = 15;
	private final static int DURACION = 2;
	
	public AguijonDeLaSerpienteInmortal() {
		super("AguijonDeLaSerpiente", DANIO_VENENO);
	}

	@Override
	public void ejecutar(Combatiente ejecutor, Combatiente objetivo) {
	    validarObjetivo(ejecutor, objetivo, false);

	    objetivo.recibirDanio(ejecutor.modificarDanioProvocado(DURACION));
	    objetivo.agregarEfecto(new Veneno(DANIO_VENENO, DURACION));
	}

}
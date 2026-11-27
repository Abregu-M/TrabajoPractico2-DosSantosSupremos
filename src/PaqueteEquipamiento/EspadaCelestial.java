package PaqueteEquipamiento;

import PaqueteCombatiente.Combatiente;

public class EspadaCelestial extends Equipamiento {
	public EspadaCelestial() {
		super("Espada Celestial", CategoriaEquipamiento.ARMA, 5, 0, 0, 0);
	}

	@Override
	public void aplicarEfecto(Combatiente combatiente) {
		combatiente.equipar(this);
	}

	@Override
	public void removerEfecto(Combatiente combatiente) {
		combatiente.desequipar(this);
	}
}

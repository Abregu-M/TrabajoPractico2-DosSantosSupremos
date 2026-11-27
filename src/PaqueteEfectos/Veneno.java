package PaqueteEfectos;

import PaqueteCombatiente.Combatiente;

public class Veneno implements Efecto {
	
	private final int danioPorTurno;
	private final int duracionInicial;
	private int turnosRestantes;
	private int turnosTranscurridos;

	
	public Veneno(int danioPorTurno, int turnosRestantes) {
	    if (danioPorTurno <= 0 || turnosRestantes <= 0) {
	        throw new IllegalArgumentException("El daño y la duración deben ser positivos.");
	    }
	    this.duracionInicial = turnosRestantes;
	    this.turnosRestantes = turnosRestantes;
	    this.turnosTranscurridos = 0;
	    this.danioPorTurno = danioPorTurno;
	}
	
	@Override
	public void aplicarAlInicioDelTurno(Combatiente combatiente) {
	    combatiente.recibirDanio(danioPorTurno);
	    turnosRestantes--;
	    turnosTranscurridos++;
	}

	@Override
	public boolean haFinalizado() {
	    return turnosRestantes <= 0;
	}
	
	@Override
	public int modificarDanioProvocado(int danio) {
		return danio;
	}
	
	public int getTurnosTranscurridos() {
	    return turnosTranscurridos;
	}

	public int getDuracionInicial() {
	    return duracionInicial;
	}

	public int getTurnosRestantes() {
	    return turnosRestantes;
	}

	public int getDanioPorTurno() {
	    return danioPorTurno;
	}
	
	@Override
	public String obtenerDescripcion() {
	    return String.format(
	        "recibe %d de daño por veneno [%d/%d].",
	        danioPorTurno,
	        turnosTranscurridos,
	        duracionInicial
	    );
	}
	
	@Override
	public String obtenerNombre() {
	    return "Envenenado";
	}
}

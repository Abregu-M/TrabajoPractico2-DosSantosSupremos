package PaquetePresentacion;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import PaqueteAcontecimientos.*;
import PaqueteCombatiente.Combatiente;
import PaqueteTorneo.Pareja;
import PaqueteEquipamiento.Equipamiento;

// Unica clase que escribe por pantalla. La logica no depende de estos textos.
public class HeraldoImperial implements Observador {
	private final Map<Integer, Acontecimiento> resultados = new HashMap<>();
	private int ultimaRonda;
	private TipoAcontecimiento ultimoAcontecimiento;

	public void anunciar(String mensaje) {
		System.out.println(mensaje);
	}

	private void anunciarEvento(String tipo, String mensaje) {
		int espacios = (14 - tipo.length()) / 2;
		String etiqueta = " ".repeat(espacios) + tipo;
		anunciar(String.format("    [%-13s] %s", etiqueta, mensaje));
	}

	public void mostrarEstado(Combatiente c) {
		anunciar(String.format("  %-15s Vida %3d/%-3d  Energia %2d/%-2d", c.getNombre(), c.getVidaActual(),
				c.getVidaMaxima(), c.getEnergiaActual(), c.getEnergiaMaxima()));
	}

	public void mostrarInscripciones(List<Pareja> parejas) {
		anunciar("\n================= EL TORNEO DE LOS INMORTALES ==================");
		anunciar("============ La eleccion de los Dos Santos Supremos ============");

		for (int i = 0; i < parejas.size(); i++) {
			Pareja pareja = parejas.get(i);

			anunciar(String.format("\n  Pareja %d", pareja.getId()));

			for (Combatiente combatiente : pareja.getIntegrantes()) {
				String equipamientos = combatiente.getEquipamientos().isEmpty() ? "Sin equipamiento"
						: combatiente.getEquipamientos().stream().map(Equipamiento::getNombre)
								.collect(java.util.stream.Collectors.joining(", "));

				anunciar(String.format("     %-15s | %s", combatiente.getNombre(), equipamientos));
			}
		}
	}

	@Override
	public void notificar(Acontecimiento e) {
		switch (e.getTipo()) {
		case INICIO_COMBATE:
			if (e.getRonda() != ultimaRonda) {
				ultimaRonda = e.getRonda();
				anunciar("\n=========================== RONDA " + ultimaRonda + " ==========================");
			}
			anunciar("\n  " + e.obtenerDatos());
			break;
		case INICIO_ASALTO:
			anunciar(String.format("\n-------------------------- ASALTO %s", e.obtenerDatos())
					+ " ---------------------------");
			break;

		case ESTADO_COMBATIENTE:

		    anunciar("                 - ESTADO DE LOS COMBATIENTES -");

		    for (FichaCombatiente ficha : e.getFichasCombatientes()) {

		        String nombre = ficha.getNombre();

		        for (String estado : ficha.getEstados()) {
		            nombre += " <" + estado + ">";
		        }

		        anunciar("\n  " + nombre);

		        anunciar(String.format("  ID: %d | Vida: %d/%d | Energía: %d/%d",
		                ficha.getId(), ficha.getVidaActual(), ficha.getVidaMaxima(),
		                ficha.getEnergiaActual(), ficha.getEnergiaMaxima()));

		        if (ficha.getVidaActual() <= 0) {
		            anunciar("  [FUERA DE COMBATE]");
		        } else {
		            anunciar("  Técnicas:");

		            for (FichaTecnica tecnica : ficha.getTecnicas()) {
		                anunciar(String.format("    - %-30s | Usos restantes: %d",
		                        tecnica.getNombre(), tecnica.getUsosRestantes()));
		            }
		        }
		    }

		    anunciar("---------------------------------------------------------------");
		    break;
		case ACCION_REALIZADA:
			if (ultimoAcontecimiento != null) {
				anunciar("");
			}

			anunciar(String.format("  ▶ %s", e.getAtacante().toUpperCase()));
			anunciar(String.format("    %s → %s", e.getAccion(), e.getObjetivo()));

			int diferencia = e.getVidaAntes() - e.getVidaDespues();

			if (diferencia >= 0) {
				anunciar(String.format("    Daño: %d (%d -> %d)", diferencia, e.getVidaAntes(), e.getVidaDespues()));
			} else {
				anunciar(String.format("    Curación: %d (%d -> %d)", Math.abs(diferencia), e.getVidaAntes(),
						e.getVidaDespues()));
			}

			break;
		case ELIMINACION:
			anunciarEvento("ELIMINADA", e.obtenerDatos());
			break;
		case RESULTADO_COMBATE:
			resultados.put(e.getIdPrimera(), e);
			resultados.put(e.getIdSegunda(), e);
			anunciar("\n  RESULTADO - RONDA " + e.getRonda());
			anunciar("  " + e.obtenerDatos().replace("\n", "\n  "));
			break;
		case PROCLAMACION:
			anunciar("\n===============================================================");
			anunciar("      EL TORNEO DE LOS INMORTALES YA TIENE A SUS GANADORES");
			anunciar("       " + e.obtenerDatos());
			anunciar("===============================================================");
			break;
		case DETERMINACION_ACTIVADA:
			anunciarEvento("DETERMINACIÓN", e.obtenerDatos() + ": aumenta su daño básico.");
			break;
		case VENENO_APLICADO:
			anunciarEvento("VENENO", e.obtenerDatos() + " sufre envenenamiento.");
			break;
		case DANIO_POR_VENENO:
			anunciarEvento("VENENO", e.obtenerDatos());
			break;
		case VENENO_FINALIZADO:
			anunciarEvento("VENENO", e.obtenerDatos());
			break;
		default:
			break;
		}
		ultimoAcontecimiento = e.getTipo();
	}

	public void mostrarTabla(List<Pareja> posiciones) {
		anunciar("\nTABLA DE POSICIONES");
		anunciar(String.format("%-5s %-36s %-7s %-7s", "Pos.", "Pareja", "Ronda", "Vida"));
		anunciar("---------------------------------------------------------------");
		int posicion = 1;
		for (Pareja p : posiciones) {
			Acontecimiento e = resultados.get(p.getId());
			anunciar(String.format("%-5d %-36s %-7d %-7d", posicion++, p.getNombre(), e.getRonda(),
					e.vidaDe(p.getId())));
		}
		anunciar("---------------------------------------------------------------");
		anunciar("Orden: ultima ronda jugada, vida final y menor identificador.");
	}
}

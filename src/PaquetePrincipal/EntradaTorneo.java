package PaquetePrincipal;

import java.util.Scanner;
import java.util.NoSuchElementException;
import PaqueteCombatiente.Combatiente;
import PaqueteCombatiente.CreadorCombatientes;
import PaqueteCombatiente.Escuela;
import PaquetePresentacion.HeraldoImperial;
import PaqueteTorneo.Pareja;
import PaqueteTorneo.Torneo;
import PaqueteTecnica.Tecnica;
import PaqueteEquipamiento.Equipamiento;

public class EntradaTorneo {
	private final Scanner scanner;
	private final HeraldoImperial heraldo;
	private final CreadorCombatientes creador;
	private final Escuela[] escuelas;
	private final String[] ventajas = {
		    "[+ 5 Daño provocado]",
		    "[- 3 Daño recibido]",
		    "[- 2 Costo de técnicas]"
		};
	

	public EntradaTorneo(Scanner scanner, HeraldoImperial heraldo, CreadorCombatientes creador, Escuela[] escuelas) {
		this.scanner = scanner;
		this.heraldo = heraldo;
		this.creador = creador;
		this.escuelas = escuelas.clone();
	}

	public Torneo cargarTorneo() {

		heraldo.anunciar("=================== INSCRIPCIÓN DEL TORNEO ===================");
		
		heraldo.anunciar("\nModalidad de inscripción:");
		heraldo.anunciar("  1. Carga manual de todas las parejas");
		heraldo.anunciar("  2. Crear primera pareja manualmente y completar el resto");

		int modalidad = leerOpcion(2);

		int cantidad;
		do {
			cantidad = leerEntero("Ingrese la cantidad de parejas (4 u 8):");
			if (cantidad != 4 && cantidad != 8) {
				heraldo.anunciar("El torneo debe tener 4 u 8 parejas.");
			}
		} while (cantidad != 4 && cantidad != 8);

		Torneo torneo = new Torneo(20);

		if (modalidad == 1) {
			cargarParejasManualmente(torneo, cantidad);
		} else {
			cargarParejasMixtas(torneo, cantidad);
		}

		return torneo;
	}

	private Combatiente cargarCombatiente(String titulo) {
		heraldo.anunciar("\n" + titulo);
		String nombre;
		do {
			heraldo.anunciar("\nNOMBRE DEL COMBATIENTE:");
			nombre = leerLinea().trim();
			if (nombre.isEmpty()) {
				heraldo.anunciar("El nombre no puede estar vacio.");
			}
		} while (nombre.isEmpty());

		String[] tipos = creador.getTiposDisponibles();

		heraldo.anunciar("\nTIPO DE COMBATIENTE:");

		for (int i = 0; i < tipos.length; i++) {
		    heraldo.anunciar(String.format(
		        " %d. %s \n    %s\n",
		        i + 1, tipos[i], ventajas[i]
		    ));
		}

		int tipo = leerOpcion(tipos.length);

		heraldo.anunciar("\nESCUELA:");

		for (int i = 0; i < escuelas.length; i++) {
		    Escuela escuela = escuelas[i];

		    heraldo.anunciar(String.format(" %d.       - %-13s -", i + 1, escuela.getNombre()));

		    heraldo.anunciar("   Técnicas:");

		    for (Tecnica tecnica : escuela.getTecnicasIniciales()) {
		        heraldo.anunciar("     - " + tecnica.getNombre());
		        heraldo.anunciar("        [" + tecnica.getDescripcion() + "]\n");
		    }

		    heraldo.anunciar("   Equipamiento:");

		    for (Equipamiento equipo : escuela.getEquipoInicial()) {
		    	heraldo.anunciar(String.format("     - %-25s [%s]",
		    	        equipo.getNombre(), equipo.getDescripcion()));
		    }

		    heraldo.anunciar("");
		}

		int opcionEscuela = leerOpcion(escuelas.length);
		
		return creador.crear(tipos[tipo - 1], nombre, escuelas[opcionEscuela - 1]);
	}

	private int leerOpcion(int maximo) {
		int opcion;
		do {
			opcion = leerEntero("\nSeleccione una opción:");
			if (opcion < 1 || opcion > maximo) {
				heraldo.anunciar("Ingrese una opcion entre 1 y " + maximo + ".");
			}
		} while (opcion < 1 || opcion > maximo);
		return opcion;
	}

	private int leerEntero(String mensaje) {
		// Leer siempre lineas evita dejar pendiente el Enter de nextInt().
		while (true) {
			heraldo.anunciar(mensaje);
			String linea = leerLinea();
			try {
				return Integer.parseInt(linea.trim());
			} catch (NumberFormatException e) {
				heraldo.anunciar("Debe ingresar un numero entero.");
			}
		}
	}

	private String leerLinea() {
		if (!scanner.hasNextLine()) {
			throw new NoSuchElementException("Se termino la entrada de datos.");
		}
		return scanner.nextLine();
	}

	private void cargarParejasManualmente(Torneo torneo, int cantidad) {
		for (int i = 1; i <= cantidad; i++) {
			heraldo.anunciar("\n-------------------------- PAREJA " + i + " --------------------------");

			Combatiente primero = cargarCombatiente("PRIMER INTEGRANTE");
			Combatiente segundo = cargarCombatiente("SEGUNDO INTEGRANTE");

			Pareja pareja = new Pareja(primero, segundo);
			torneo.inscribir(pareja);

			heraldo.anunciar("Pareja inscripta: " + pareja.getNombre());
		}
	}

	private void cargarParejasMixtas(Torneo torneo, int cantidad) {
		heraldo.anunciar("\n-------------------------- PAREJA 1 --------------------------");

		Combatiente primero = cargarCombatiente("PRIMER INTEGRANTE");
		Combatiente segundo = cargarCombatiente("SEGUNDO INTEGRANTE");

		torneo.inscribir(new Pareja(primero, segundo));

		String[][] participantes = { { "Liang Feng", "Cultivador de la Espada", "Escuela de la Espada Celestial" },
				{ "Aurelia", "Hechicero del Vacio", "Palacio del Vacio" },

				{ "Wei Chen", "Monje del Cuerpo Celestial", "Monasterio del Cuerpo Dorado" },
				{ "Kael Storm", "Cultivador de la Espada", "Escuela de la Espada Celestial" },

				{ "Shen Rui", "Hechicero del Vacio", "Palacio del Vacio" },
				{ "Valeria", "Monje del Cuerpo Celestial", "Monasterio del Cuerpo Dorado" },

				{ "Darius Blackthorn", "Cultivador de la Espada", "Escuela de la Espada Celestial" },
				{ "Yun Hua", "Hechicero del Vacio", "Palacio del Vacio" },

				{ "Bai Long", "Monje del Cuerpo Celestial", "Monasterio del Cuerpo Dorado" },
				{ "Eldric", "Cultivador de la Espada", "Escuela de la Espada Celestial" },

				{ "Feng Wu", "Hechicero del Vacio", "Palacio del Vacio" },
				{ "Morgana", "Monje del Cuerpo Celestial", "Monasterio del Cuerpo Dorado" },

				{ "Cassian Veyr", "Cultivador de la Espada", "Escuela de la Espada Celestial" },
				{ "Su Mei", "Hechicero del Vacio", "Palacio del Vacio" } };

		for (int i = 0; i < (cantidad - 1) * 2; i += 2) {
			Combatiente a = creador.crear(participantes[i][1], participantes[i][0], buscarEscuela(participantes[i][2]));

			Combatiente b = creador.crear(participantes[i + 1][1], participantes[i + 1][0],
					buscarEscuela(participantes[i + 1][2]));

			Pareja pareja = new Pareja(a, b);
			torneo.inscribir(pareja);

			heraldo.anunciar("Pareja inscripta: " + pareja.getNombre());
		}
	}

	private Escuela buscarEscuela(String nombre) {
		for (Escuela escuela : escuelas) {
			if (escuela.getNombre().equals(nombre)) {
				return escuela;
			}
		}

		throw new IllegalArgumentException("Escuela inexistente: " + nombre);
	}

}

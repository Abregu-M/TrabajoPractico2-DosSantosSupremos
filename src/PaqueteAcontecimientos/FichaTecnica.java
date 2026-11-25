package PaqueteAcontecimientos;

public final class FichaTecnica {

    private final String nombre;
    private final int usosRestantes;

    public FichaTecnica(String nombre, int usosRestantes) {
        if (nombre == null || usosRestantes < 0) {
            throw new IllegalArgumentException("Ficha tecnica invalida.");
        }

        this.nombre = nombre;
        this.usosRestantes = usosRestantes;
    }

    public String getNombre() {
        return nombre;
    }

    public int getUsosRestantes() {
        return usosRestantes;
    }
}
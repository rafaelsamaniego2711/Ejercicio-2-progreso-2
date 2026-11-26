public class AnalizadorProyecto {
    private Modulo[] modulos;

    public AnalizadorProyecto(Modulo[] modulos) {
        this.modulos = modulos;
    }

    public String listarModulos() {
        String resultado = "";
        if (modulos == null) {
            return resultado;
        }
        for (int i = 0; i < modulos.length; i++) {
            if (modulos[i] != null) {
                resultado += modulos[i].mostrarInformacion() + "\n";
            }
        }
        return resultado;
    }

    public int contarTerminados() {
        int contador = 0;
        if (modulos == null) {
            return contador;
        }
        for (int i = 0; i < modulos.length; i++) {
            if (modulos[i] != null && modulos[i].isTerminado()) {
                contador++;
            }
        }
        return contador;
    }

    public double calcularProgresoPromedio() {
        if (modulos == null) {
            return 0.0;
        }
        int suma = 0;
        int validos = 0;
        for (int i = 0; i < modulos.length; i++) {
            if (modulos[i] != null) {
                suma += modulos[i].getProgreso();
                validos++;
            }
        }
        return validos > 0 ? (double) suma / validos : 0.0;
    }

    public Modulo buscarModulo(String nombre) {
        if (modulos == null || nombre == null) {
            return null;
        }
        for (int i = 0; i < modulos.length; i++) {
            if (modulos[i] != null && nombre.equals(modulos[i].getNombre())) {
                return modulos[i];
            }
        }
        return null;
    }

    public Modulo obtenerMenorProgreso() {
        if (modulos == null) {
            return null;
        }
        Modulo menor = null;
        for (int i = 0; i < modulos.length; i++) {
            if (modulos[i] != null) {
                if (menor == null || modulos[i].getProgreso() < menor.getProgreso()) {
                    menor = modulos[i];
                }
            }
        }
        return menor;
    }
}

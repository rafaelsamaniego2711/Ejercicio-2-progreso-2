public class Main {
    public static void main(String[] args) {
        Modulo[] modulos = new Modulo[5];
        modulos[0] = new Modulo("Autenticación", "Java", 100, true);
        modulos[1] = new Modulo("Inventario", "Java", 75, false);
        modulos[2] = new Modulo("Reportes", "Python", 100, true);
        modulos[3] = new Modulo("Notificaciones", "TypeScript", 40, false);
        modulos[4] = new Modulo("Pagos", "Java", 60, false);

        AnalizadorProyecto analizador = new AnalizadorProyecto(modulos);

        System.out.println(analizador.listarModulos());
        System.out.println("Terminados: " + analizador.contarTerminados());
        System.out.printf("Progreso promedio: %.2f%%%n", analizador.calcularProgresoPromedio());

        Modulo auth = analizador.buscarModulo("Autenticación");
        System.out.println("Buscar Autenticación: " + (auth != null ? auth.mostrarInformacion() : "No encontrado"));

        Modulo noExiste = analizador.buscarModulo("Facturación");
        System.out.println("Buscar Facturación: " + (noExiste != null ? noExiste.mostrarInformacion() : "null"));

        Modulo menorProgreso = analizador.obtenerMenorProgreso();
        System.out.println("Menor progreso: " + (menorProgreso != null ? menorProgreso.mostrarInformacion() : "Ninguno"));
    }
}

public class Gimnasio {
    private Miembro[] miembros = new Miembro[5];
    private Entrenador[] entrenadores = new Entrenador[5];
    private Rutina[] rutinas = new Rutina[5];
    private int cantM, cantE, cantR;

    public void agregarMiembro(Miembro m) {
        if (cantM == miembros.length) miembros = crecerMiembros();
        miembros[cantM++] = m;
    }

    public void agregarEntrenador(Entrenador e) {
        if (cantE == entrenadores.length) entrenadores = crecerEntrenadores();
        entrenadores[cantE++] = e;
    }

    public void agregarRutina(Rutina r) {
        if (cantR == rutinas.length) rutinas = crecerRutinas();
        rutinas[cantR++] = r;
    }

    private Miembro[] crecerMiembros() {
        Miembro[] nuevo = new Miembro[miembros.length*2];
        for (int i=0;i<miembros.length;i++) nuevo[i]=miembros[i];
        return nuevo;
    }
    private Entrenador[] crecerEntrenadores() {
        Entrenador[] nuevo = new Entrenador[entrenadores.length*2];
        for (int i=0;i<entrenadores.length;i++) nuevo[i]=entrenadores[i];
        return nuevo;
    }
    private Rutina[] crecerRutinas() {
        Rutina[] nuevo = new Rutina[rutinas.length*2];
        for (int i=0;i<rutinas.length;i++) nuevo[i]=rutinas[i];
        return nuevo;
    }

    public int getCantMiembros() { return cantM; }
    public int getCantEntrenadores() { return cantE; }
    public int getCantRutinas() { return cantR; }
    public Miembro[] getMiembros() { return miembros; }
    public Entrenador[] getEntrenadores() { return entrenadores; }
    public Rutina[] getRutinas() { return rutinas; }
}

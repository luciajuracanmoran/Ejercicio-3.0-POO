public class Miembro {
    private String nombre, membresia;
    private Rutina rutina;
    private Entrenador entrenador;

    public Miembro(String n, String m) { nombre=n; membresia=m; }
    public String getNombre() { return nombre; }
    public void asignarRutina(Rutina r) { rutina=r; }
    public Rutina getRutina() { return rutina; }
    public void asignarEntrenador(Entrenador e) { entrenador=e; }
    public Entrenador getEntrenador() { return entrenador; }
}

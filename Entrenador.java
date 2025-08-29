public class Entrenador {
    private final String nombre;
    private Miembro[] alumnos = new Miembro[5];
    private int cantAlumnos;

    public Entrenador(String n) { nombre=n; }
    public String getNombre() { return nombre; }

    public void agregarAlumno(Miembro m) {
        if (cantAlumnos==alumnos.length) {
            Miembro[] nuevo=new Miembro[alumnos.length*2];
            for(int i=0;i<alumnos.length;i++) nuevo[i]=alumnos[i];
            alumnos=nuevo;
        }
        alumnos[cantAlumnos++]=m;
    }
    public int getCantidadAlumnos() { return cantAlumnos; }
}

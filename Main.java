public class Main {
    public static void main(String[] args) {
        Gimnasio g = new Gimnasio();

        Entrenador e1 = new Entrenador("Ana");
        Entrenador e2 = new Entrenador("Carlos");
        g.agregarEntrenador(e1); g.agregarEntrenador(e2);

        Rutina r1 = new Rutina("Cardio", true);
        Rutina r2 = new Rutina("Pesas", true);
        g.agregarRutina(r1); g.agregarRutina(r2);

        Miembro m1 = new Miembro("Juan","Mensual");
        m1.asignarRutina(r1); m1.asignarEntrenador(e1); e1.agregarAlumno(m1);
        g.agregarMiembro(m1);

        Miembro m2 = new Miembro("Maria","Anual");
        m2.asignarRutina(r2); m2.asignarEntrenador(e2); e2.agregarAlumno(m2);
        g.agregarMiembro(m2);

        System.out.println("Miembros: " + g.getCantMiembros());
        System.out.println("Entrenadores: " + g.getCantEntrenadores());
        System.out.println("Rutinas: " + g.getCantRutinas());
    }
}
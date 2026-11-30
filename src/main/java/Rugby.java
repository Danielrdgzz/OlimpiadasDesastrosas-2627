import java.util.Random;

public class Rugby extends DeporteDeBalon {

    private Random random = new Random();

    public Rugby() { super("Rugby"); }

    @Override
    public void competir(String pais1, String pais2) {
        presentarCompeticion(pais1, pais2);
        reiniciarMarcador();
        mostrarMarcador(pais1, pais2);

        for(int turno = 1; turno <=8; turno++) {

            int participante = random.nextInt(2) + 1;
            String paisAtaca;

            if(participante == 1) {
                paisAtaca = pais1;
            } else {
                paisAtaca = pais2;
            }

            int acontecimiento = random.nextInt(3);

            if (acontecimiento == 0) {
                System.out.println("Turno: " + turno);
                System.out.println("Equipo Atacante: " + paisAtaca);
                System.out.println("Resultado del Ataque: Ensayo (+5 puntos)");
                anotar(participante, 5);
            } else if (acontecimiento == 1) {
                System.out.println("Turno: " + turno);
                System.out.println("Equipo Atacante: " + paisAtaca);
                System.out.println("Resultado del Ataque: Avance Detenido (0 puntos)");
            } else {
                System.out.println("Turno: " + turno);
                System.out.println("Equipo Atacante: " + paisAtaca);
                System.out.println("Resultado del Ataque: Pérdida del Balón (0 puntos)");
            }

        mostrarMarcador(pais1, pais2);
        pausa();
        }

        mostrarResultado(pais1, pais2);
    }
}

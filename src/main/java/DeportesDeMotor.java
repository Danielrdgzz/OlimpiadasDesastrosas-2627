import java.util.concurrent.ThreadLocalRandom;

public abstract class DeportesDeMotor extends Deporte {

    protected double marca1;
    protected double marca2;

    public DeportesDeMotor(String nombre, double marca1, double marca2) {
        super(nombre);
        this.marca1 = marca1;
        this.marca2 = marca2;
    }

    protected double registrarMarca(String pais) {
        double valorAleatorio = ThreadLocalRandom.current().nextDouble(marca1, marca2);

        System.out.println(pais + "ha hecho una marca de " + valorAleatorio);
        return valorAleatorio;
    }

    protected void anunciarResultado(String pais1, int puntos1, String pais2, int puntos2) {
        System.out.println("\nRESULTADO: " + pais1 + " " + puntos1
                + " - " + puntos2 + " " + pais2);

        if (puntos1 > puntos2) {
            System.out.println("Ganador: " + pais1);
        } else if (puntos2 > puntos1) {
            System.out.println("Ganador: " + pais2);
        } else {
            System.out.println("Empate entre " + pais1 + " y " + pais2);
        }
    }
}


}

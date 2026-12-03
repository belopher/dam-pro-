package juego.mision07;
/**
 * belopher
 * version 1.0.0
 */
public final class Partida {
    private Partida() {
    }

    public static void main(String[] args) {
        EscudoRunico escudo = new EscudoRunico("Égida", 25);

        System.out.println(escudo.bloquear());
        System.out.println(escudo.bloquear());
        System.out.println(escudo.recargar());
        System.out.println(escudo.recargar());
        System.out.println(escudo.recargar());
    }
}
public class Main {
    public static void main(String[] args) {
        Aplicacao appGratuito = new Aplicacao();
        appGratuito.configurarPerfil(PerfilUsuario.GRATUITO);
        appGratuito.iniciar();

        Aplicacao appBasico = new Aplicacao();
        appBasico.configurarPerfil(PerfilUsuario.BASICO);
        appBasico.iniciar();

        Aplicacao appUltimate = new Aplicacao();
        appUltimate.configurarPerfil(PerfilUsuario.ULTIMATE);
        appUltimate.iniciar();
    }
}
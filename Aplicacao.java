public class Aplicacao {
    private ConexaoSGBD conexaoSGBD;

    public void configurarPerfil(PerfilUsuario perfil) {
        switch (perfil) {
            case GRATUITO:
                this.conexaoSGBD = new ParadoxAdapter(new Paradox());
                break;
            case BASICO:
                this.conexaoSGBD = new FirebirdAdapter(new Firebird());
                break;
            case ULTIMATE:
                this.conexaoSGBD = new MySQLAdapter(new MySQL());
                break;
        }
    }

    public void iniciar() {
        if (this.conexaoSGBD != null) {
            this.conexaoSGBD.conectar();
        } else {
            System.out.println("Perfil nao configurado.");
        }
    }
}
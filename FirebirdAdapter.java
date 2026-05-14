public class FirebirdAdapter implements ConexaoSGBD {
    private Firebird firebird;

    public FirebirdAdapter(Firebird firebird) {
        this.firebird = firebird;
    }

    @Override
    public void conectar() {
        this.firebird.conectarMultiUserSingleTransaction();
    }
}
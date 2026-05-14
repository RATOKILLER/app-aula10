public class ParadoxAdapter implements ConexaoSGBD {
    private Paradox paradox;

    public ParadoxAdapter(Paradox paradox) {
        this.paradox = paradox;
    }

    @Override
    public void conectar() {
        this.paradox.conectarSingleUserSingleTransaction();
    }
}
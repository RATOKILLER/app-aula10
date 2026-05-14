public class MySQLAdapter implements ConexaoSGBD {
    private MySQL mySQL;

    public MySQLAdapter(MySQL mySQL) {
        this.mySQL = mySQL;
    }

    @Override
    public void conectar() {
        this.mySQL.conectarMultiUserMultiTransaction();
    }
}
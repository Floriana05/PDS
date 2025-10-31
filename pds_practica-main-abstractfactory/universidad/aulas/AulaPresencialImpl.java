package universidad.aulas;

public class AulaPresencialImpl implements Aula {
    int numero;
    public AulaPresencialImpl(int numero){
        this.numero=numero;
    }

    @Override
    public int getNumero() {
        return numero;
    }
}

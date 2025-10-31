package universidad.aulas;

public class AulavirtualImpl implements Aula{
    int id;
    public AulavirtualImpl(int id){
        this.id=id;
    }

    @Override
    public int getNumero() {
        return id;
    }
}

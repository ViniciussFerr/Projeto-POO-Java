package prog14;

import java.util.ArrayList;

public class Aluno extends Usuario{

    private ArrayList<String> materiasIDs = new ArrayList<String>();
    private String turmaID;

    protected String getTurmaID() {
        return turmaID;
    }

    protected ArrayList<String> getMateriaID() {
        return materiasIDs;
    }

    public Aluno(String nome, String ID, String tipo) {
        super(nome, ID, tipo);
    }
}

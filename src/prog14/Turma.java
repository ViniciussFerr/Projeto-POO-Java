package prog14;

import java.util.ArrayList;

public class Turma {
    private String ano;
    private String ID;
    private ArrayList<String> professoresIDs = new ArrayList<String>();
    private ArrayList<String> alunosIDs = new ArrayList<String>();

    protected String getAno() {
        return ano;
    }

    protected String getTurmaId() {
        return ID;
    }

    protected ArrayList<String> getProfessoresIDs() {
        return professoresIDs;
    }

    protected ArrayList<String> getAlunosIDs() {
        return alunosIDs;
    }

    protected void setProfessores(String professorID){
        professoresIDs.add(professorID);
    }

    protected void setProfessores(String professorID){
        professoresIDs.add(professorID);
    }

    protected void setAlunosIDs(String alunosID) {
        alunosIDs.add(alunosID);
    }

    protected void setAlunosIDs(String alunosID) {
        alunosIDs.add(alunosID);
    }

    public Turma(String ano, String ID) {
        this.ano = ano;
        this.ID = ID;
    }
}

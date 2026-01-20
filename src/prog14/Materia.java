package prog14;

import java.util.ArrayList;

public class Materia {
    private String nome;
    private String ID;
    private String professorID;
    private ArrayList<String> alunosIDs = new ArrayList<String>();

    protected String getNome(){
        return nome;
    }

    protected String getMateriaID(){
        return ID;
    }

    protected String getProfessorID(){
        return professorID;
    }

    protected ArrayList<String> getAlunosIDs(){
        return alunosIDs;
    }

    protected void setNome(String nome){
        this.nome = nome;
    }

    protected void setMateriaID(String materiaID){
        this.ID = materiaID;
    }

    protected void setProfessorID(String professorID){
        this.professorID = professorID;
    }

    protected void setNewAlunoID(String alunoID) {
        this.alunosIDs.add(alunoID);
    }

    protected void setAlunosIDs(ArrayList<String> alunosIDs){
        this.alunosIDs = alunosIDs;
    }

    public Materia(String nome, String ID){
        this.nome = nome;
        this.ID = ID;
    }
}

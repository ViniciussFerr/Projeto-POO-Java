package prog14;

import java.util.ArrayList;

public class Professor extends Usuario{
    private ArrayList<String> turmasIDs = new ArrayList<String>();
    private ArrayList<String> materiasIDs = new ArrayList<String>();

    public ArrayList<String> getTurmasIDs() {
        return turmasIDs;
    }

    public void setTurmasIDs(ArrayList<String> turmasIDs) {
        this.turmasIDs = turmasIDs;
    }

    public ArrayList<String> getMateriasIDs() {
        return materiasIDs;
    }

    public void setMateriasIDs(ArrayList<String> materiasIDs) {
        this.materiasIDs = materiasIDs;
    }

    public Professor(String nome, String ID, String tipo){
        super(nome, ID, tipo);
    }

}

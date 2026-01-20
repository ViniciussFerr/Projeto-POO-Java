package prog14;

import java.util.ArrayList;

public class DB {
    private ArrayList<Usuario> usuarios = new ArrayList<Usuario>();
    private ArrayList<Aluno> alunos = new ArrayList<Aluno>();
    private ArrayList<Professor> professores = new ArrayList<Professor>();
    private ArrayList<Adm> Adms = new ArrayList<Adm>();
    private ArrayList<Materia> materias = new ArrayList<Materia>();
    private ArrayList<Turma> turmas = new ArrayList<Turma>();

    protected Usuario getUsuarioByName(String nome) {

        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getNome().equals(nome)) {
                return usuarios.get(i);
            }
        }

        System.out.println("Usuario nao encontrado!");
        return null;
    }

    protected Usuario getUsuarioByID(String id) {

        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getID().equals(id)) {
                return usuarios.get(i);
            }
        }
        System.out.println("usuario nao encontrado");
        return null;
    }

    protected void showAllUsuarios() {
        for(int i = 0; i < usuarios.size(); i++ ) {
            System.out.println("Nome: " + usuarios.get(i).getNome() + "ID: " + usuarios.get(i).getID() + "Tipo: " + usuarios.get(i).getTipo());
        }
    }

    protected void showAllUsuariosAlunos() {
        for(int i = 0; i < alunos.size(); i++ ) {
            System.out.println("Nome: " + alunos.get(i).getNome() + "ID: " + alunos.get(i).getID() + "Tipo: " + alunos.get(i).getTipo());
        }
    }

    protected void showAllUsuariosProfessores() {
        for(int i = 0; i < professores.size(); i++ ) {
            System.out.println("Nome: " + professores.get(i).getNome() + "ID: " + professores.get(i).getID() + "Tipo: " + professores.get(i).getTipo());
        }
    }

    private void setUsuario(String nome, String ID, String tipo){

        for (int i = 0; i < usuarios.size(); i++){
            if(usuarios.get(i).getNome().equals(nome) || usuarios.get(i).getID().equals(ID)){
                System.out.println("Esse usuario ja existe!");
                return;
            }
        }

        Usuario usuario = new Usuario(nome, ID, tipo);

        usuarios.add(usuario);

        if (tipo.equals("aluno")) {
            setUsuarioAluno(nome, ID, tipo);

        } else if (tipo.equals("professor")) {
            setUsuarioProfessor(nome, ID, tipo);

        }
    }

    private void setUsuarioAluno(String nome, String ID, String tipo) {
        Aluno usuario = new Aluno(nome, ID, tipo);

        alunos.add(usuario);
    }

    private void setUsuarioProfessor(String nome, String ID, String tipo){
        Professor usuario = new Professor(nome, ID, tipo);

        professores.add(usuario);
    }

    private void setMaterias(String nome, String ID) {
        Materia materia = new Materia(nome, ID);

        materias.add(materia);
    }

    private void setTurmas(String ano, String ID){
        Turma turma = new Turma(ano, ID);

        turmas.add(turma);
    }



}



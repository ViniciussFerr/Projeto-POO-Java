package prog14;

public class Usuario {
    private String nome;
    private String ID;
    private String tipo;

    protected String getNome(){
        return nome;
    }

    protected String getID(){
        return ID;
    }

    protected String getTipo(){
        return tipo;
    }

    public Usuario(String nome, String ID, String tipo) {
        this.nome = nome;
        this.ID = ID;
        this.tipo = tipo;
    }
}

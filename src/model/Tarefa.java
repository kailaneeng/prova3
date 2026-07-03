package model;

public class Tarefa {

    private int id;
    private String titulo;
    private String responsavel;
    private String prioridade;
    private Projeto projeto;

    public Tarefa() {
    }

    public Tarefa(int id, String titulo, String responsavel, String prioridade, Projeto projeto) {
        this.id = id;
        this.titulo = titulo;
        this.responsavel = responsavel;
        this.prioridade = prioridade;
        this.projeto = projeto;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

    public String getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(String prioridade) {
        this.prioridade = prioridade;
    }

    public Projeto getProjeto() {
        return projeto;
    }

    public void setProjeto(Projeto projeto) {
        this.projeto = projeto;
    }
}
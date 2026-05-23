package model;

public class Espaco {

    private int    id;
    private String nome;
    private String descricao;
    private int    capacidade;
    private String regras;
    private boolean ativo;

    public Espaco(int id, String nome, String descricao, int capacidade, String regras, boolean ativo) {
        this.id         = id;
        this.nome       = nome;
        this.descricao  = descricao;
        this.capacidade = capacidade;
        this.regras     = regras;
        this.ativo      = ativo;
    }

    public int getId()                  { return id; }
    public void setId(int id)           { this.id = id; }

    public String getNome()             { return nome; }
    public void setNome(String nome)    { this.nome = nome; }

    public String getDescricao()                { return descricao; }
    public void setDescricao(String descricao)  { this.descricao = descricao; }

    public int getCapacidade()              { return capacidade; }
    public void setCapacidade(int n)        { this.capacidade = n; }

    public String getRegras()               { return regras; }
    public void setRegras(String regras)    { this.regras = regras; }

    public boolean isAtivo()                { return ativo; }
    public void setAtivo(boolean ativo)     { this.ativo = ativo; }

    public String toString() { return nome; }
}

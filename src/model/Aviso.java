package model;

import java.util.Date;

public class Aviso {

    private int    id;
    private String titulo;
    private String conteudo;
    private Date   dataPublicacao;
    private boolean ativo;

    public Aviso(int id, String titulo, String conteudo, Date dataPublicacao, boolean ativo) {
        this.id             = id;
        this.titulo         = titulo;
        this.conteudo       = conteudo;
        this.dataPublicacao = dataPublicacao;
        this.ativo          = ativo;
    }

    public int getId()              { return id; }
    public String getTitulo()       { return titulo; }
    public String getConteudo()     { return conteudo; }
    public Date getDataPublicacao() { return dataPublicacao; }
    public boolean isAtivo()        { return ativo; }
}

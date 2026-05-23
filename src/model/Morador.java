package model;

public class Morador extends Usuario {

    private String apartamento;
    private int    advertencias;

    public Morador(int id, String nome, String email, String senha, String apartamento) {
        super(id, nome, email, senha, TipoUsuario.MORADOR);
        this.apartamento  = apartamento;
        this.advertencias = 0;
    }

    public String getApartamento()                { return apartamento; }
    public void setApartamento(String apartamento){ this.apartamento = apartamento; }

    public int getAdvertencias()              { return advertencias; }
    public void setAdvertencias(int n)        { this.advertencias = n; }
    public void incrementarAdvertencias()     { this.advertencias++; }
}

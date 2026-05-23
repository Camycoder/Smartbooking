package model;

import java.util.Date;

public class Entrega {

    private int    id;
    private String apartamento;
    private String destinatario;
    private String descricao;
    private Date   dataHora;
    private boolean retirado;

    public Entrega(int id, String apartamento, String destinatario, String descricao, Date dataHora, boolean retirado) {
        this.id           = id;
        this.apartamento  = apartamento;
        this.destinatario = destinatario;
        this.descricao    = descricao;
        this.dataHora     = dataHora;
        this.retirado     = retirado;
    }

    public int getId()                  { return id; }
    public String getApartamento()      { return apartamento; }
    public String getDestinatario()     { return destinatario; }
    public String getDescricao()        { return descricao; }
    public Date getDataHora()           { return dataHora; }
    public boolean isRetirado()         { return retirado; }
    public void setRetirado(boolean r)  { this.retirado = r; }
}

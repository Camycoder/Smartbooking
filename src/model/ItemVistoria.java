package model;

public class ItemVistoria {

    private int    id;
    private int    vistoriaId;
    private String descricao;
    private boolean ok;
    private String observacao;

    public ItemVistoria(int id, int vistoriaId, String descricao, boolean ok, String observacao) {
        this.id         = id;
        this.vistoriaId = vistoriaId;
        this.descricao  = descricao;
        this.ok         = ok;
        this.observacao = observacao == null ? "" : observacao;
    }

    public int getId()                      { return id; }
    public int getVistoriaId()              { return vistoriaId; }

    public String getDescricao()                { return descricao; }
    public void setDescricao(String descricao)  { this.descricao = descricao; }

    public boolean isOk()               { return ok; }
    public void setOk(boolean ok)       { this.ok = ok; }

    public String getObservacao()               { return observacao; }
    public void setObservacao(String obs)       { this.observacao = obs; }
}

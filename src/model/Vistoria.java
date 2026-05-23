package model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Vistoria {

    private int            id;
    private Reserva        reserva;
    private Concierge      concierge;
    private Date           dataHora;
    private String         tipo;
    private boolean        finalizada;
    private List<ItemVistoria> itens;

    public Vistoria(int id, Reserva reserva, Concierge concierge, Date dataHora, String tipo, boolean finalizada) {
        this.id         = id;
        this.reserva    = reserva;
        this.concierge  = concierge;
        this.dataHora   = dataHora;
        this.tipo       = tipo;
        this.finalizada = finalizada;
        this.itens      = new ArrayList<ItemVistoria>();
    }

    public int getId()                          { return id; }
    public Reserva getReserva()                 { return reserva; }
    public Concierge getConcierge()             { return concierge; }
    public Date getDataHora()                   { return dataHora; }
    public String getTipo()                     { return tipo; }
    public boolean isFinalizada()               { return finalizada; }
    public void setFinalizada(boolean v)        { this.finalizada = v; }
    public List<ItemVistoria> getItens()        { return itens; }

    public void adicionarItem(ItemVistoria item) {
        itens.add(item);
    }
}

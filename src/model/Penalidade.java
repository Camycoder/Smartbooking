package model;

import java.util.Date;

public class Penalidade {

    private int     id;
    private Morador morador;
    private Reserva reserva;
    private String  tipo;
    private String  motivo;
    private double  valor;
    private Date    data;

    public Penalidade(int id, Morador morador, Reserva reserva, String tipo, String motivo, double valor, Date data) {
        this.id      = id;
        this.morador = morador;
        this.reserva = reserva;
        this.tipo    = tipo;
        this.motivo  = motivo;
        this.valor   = valor;
        this.data    = data;
    }

    public int getId()          { return id; }
    public Morador getMorador() { return morador; }
    public Reserva getReserva() { return reserva; }
    public String getTipo()     { return tipo; }
    public String getMotivo()   { return motivo; }
    public double getValor()    { return valor; }
    public Date getData()       { return data; }
}

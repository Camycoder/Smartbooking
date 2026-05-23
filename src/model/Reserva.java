package model;

import java.util.Date;

public class Reserva {

    private int          id;
    private Morador      morador;
    private Espaco       espaco;
    private Date         data;
    private TurnoReserva turno;
    private StatusReserva status;
    private Date         dataCheckIn;
    private Date         dataCheckOut;

    public Reserva(int id, Morador morador, Espaco espaco, Date data, TurnoReserva turno, StatusReserva status) {
        this.id      = id;
        this.morador = morador;
        this.espaco  = espaco;
        this.data    = data;
        this.turno   = turno;
        this.status  = status;
    }

    public int getId()                      { return id; }
    public void setId(int id)               { this.id = id; }

    public Morador getMorador()             { return morador; }
    public void setMorador(Morador m)       { this.morador = m; }

    public Espaco getEspaco()               { return espaco; }
    public void setEspaco(Espaco e)         { this.espaco = e; }

    public Date getData()                   { return data; }
    public void setData(Date data)          { this.data = data; }

    public TurnoReserva getTurno()          { return turno; }
    public void setTurno(TurnoReserva t)    { this.turno = t; }

    public StatusReserva getStatus()        { return status; }
    public void setStatus(StatusReserva s)  { this.status = s; }

    public Date getDataCheckIn()            { return dataCheckIn; }
    public void setDataCheckIn(Date d)      { this.dataCheckIn = d; }

    public Date getDataCheckOut()           { return dataCheckOut; }
    public void setDataCheckOut(Date d)     { this.dataCheckOut = d; }
}

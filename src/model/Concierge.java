package model;

public class Concierge extends Usuario {

    private String turno;

    public Concierge(int id, String nome, String email, String senha, String turno) {
        super(id, nome, email, senha, TipoUsuario.CONCIERGE);
        this.turno = turno;
    }

    public String getTurno()          { return turno; }
    public void setTurno(String turno){ this.turno = turno; }
}

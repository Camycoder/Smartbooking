package model;

public enum TurnoReserva {

    MANHA("Manha (08h - 12h)"),
    TARDE("Tarde (14h - 18h)"),
    NOITE("Noite (20h - 00h)");

    private String descricao;

    TurnoReserva(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public String toString() {
        return descricao;
    }

    public static TurnoReserva fromString(String valor) {
        if (valor == null) return MANHA;
        if (valor.equalsIgnoreCase("MANHA"))  return MANHA;
        if (valor.equalsIgnoreCase("TARDE"))  return TARDE;
        if (valor.equalsIgnoreCase("NOITE"))  return NOITE;
        return MANHA;
    }
}

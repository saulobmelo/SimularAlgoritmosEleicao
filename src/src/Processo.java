public class Processo {
    private int id;
    private boolean ativo = true;
    private boolean coordenador = false;

    public Processo(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public boolean estaAtivo() {
        return ativo;
    }

    public void definirAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public boolean ehCoordenador() {
        return coordenador;
    }

    public void definirCoordenador(boolean coordenador) {
        this.coordenador = coordenador;
    }

    @Override
    public String toString() {
        return "P" + id + (coordenador ? " (Coordenador)" : "");
    }
}